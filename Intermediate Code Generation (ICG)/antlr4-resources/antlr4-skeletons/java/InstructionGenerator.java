

import java.util.*;

public class InstructionGenerator extends visitor<Void> {
    private final List<String> write_assmbly;
    private final SymbolTable symbolTable;
    private final AssemblyGenerator parent;
    private int labelCounter = 0;
    private int tempVarCount = 0;
    private int currentParamCount = 0;
    private boolean returnEncountered = false;
    private final Set<String> declaredFunctions;

    public InstructionGenerator(SymbolTable symbolTable, AssemblyGenerator parent) {
        this.write_assmbly = new ArrayList<>();
        this.symbolTable = symbolTable;
        this.parent = parent;
        this.declaredFunctions = new HashSet<>();
    }

    public List<String> getInstructions() {
        return new ArrayList<>(write_assmbly);
    }

    private String label() {
        return "L" + (labelCounter++);
    }

    public void generateStartInstructions() {
        write_assmbly.add("START:");
        write_assmbly.add("\tMOV AX, @DATA");
        write_assmbly.add("\tMOV DS, AX");
        write_assmbly.add("\tCALL main");
        write_assmbly.add("\tMOV AH, 4Ch");
        write_assmbly.add("\tINT 21h");
    }

    @Override
    public Void visitor_var_dec(C2105152Parser.var_dec content) {
        String type = content.type_specifier().getText();
        Boolean globalScope = symbolTable.scopes.isEmpty();
        
        for (var decl : content.declaration_list().declaration()) {
            String varName = decl.ID().getText();
            Boolean isArr = decl.LTHIRD() != null;
            int arraySize = 0;
            
            if (isArr) {
                if (decl.CONST_INT() == null) {
                    parent.addError("Array declaration " + varName + " missing size", decl.start.getLine());
                    continue;
                }
                try {
                    arraySize = Integer.parseInt(decl.CONST_INT().getText());
                    if (arraySize <= 0) {
                        parent.addError("Array size must be positive for " + varName, decl.start.getLine());
                        continue;
                    }
                } catch (NumberFormatException e) {
                    parent.addError("Invalid array size for " + varName, decl.start.getLine());
                    continue;
                }
            }
            
            if (globalScope && symbolTable.lookupGlobal(varName) != null) {
                parent.addError("Global variable " + varName + " already declared", decl.start.getLine());
                continue;
            }
            
            if (globalScope) {
                symbolTable.insertGlobalvar(varName, type, isArr, arraySize);
            } else {
                symbolTable.insertLocalVar(varName, type, isArr, arraySize);
            }
        }
        return null;
    }

    @Override
    public Void visitor_func_def(C2105152Parser.func_def content) {
        String funcName = content.ID().getText();
        
        if (declaredFunctions.contains(funcName)) {
            parent.addError("Function " + funcName + " already defined", content.start.getLine());
            return null;
        }
        declaredFunctions.add(funcName);
        
        write_assmbly.add(funcName + " PROC");
        write_assmbly.add("\tPUSH BP");
        write_assmbly.add("\tMOV BP, SP");
        write_assmbly.add("\tSUB SP, 100");
        
        symbolTable.enterScope();
        returnEncountered = false;
        currentParamCount = content.parameter_list() != null ? content.parameter_list().parameter().size() : 0;
        
        if (content.parameter_list() != null) {
            int memoryStack = 4;
            for (int i = 0; i < currentParamCount; i++) {
                String paramName = content.parameter_list().parameter(i).ID().getText();
                String paramType = content.parameter_list().parameter(i).type_specifier().getText();
                
                symbolTable.insertLocalVar(paramName, paramType, false, 0);
                write_assmbly.add("\tMOV AX, [BP + " + memoryStack + "]");
                write_assmbly.add("\tMOV [BP" + symbolTable.lookup(paramName).memoryStack + "], AX");
                memoryStack += 2;
            }
        }
        
        visit(content.compound_statement());
        symbolTable.exitScope();
        
        if (!returnEncountered) {
            write_assmbly.add("\tADD SP, 100");
            write_assmbly.add("\tMOV SP, BP");
            write_assmbly.add("\tPOP BP");
            write_assmbly.add("\tRET " + (currentParamCount * 2));
        }
        write_assmbly.add(funcName + " ENDP");
        
        returnEncountered = false;
        currentParamCount = 0;
        return null;
    }

    @Override
    public Void visitor_com_stat(C2105152Parser.com_stat content) {
        if (content.statements() != null) {
            int statementCount = content.statements().statement().size();
            for (int i = 0; i < statementCount; i++) {
                if (returnEncountered) {
                    if (i < statementCount - 1) {
                        parent.addError("Unreachable code after return statement", 
                            content.statements().statement(i + 1).start.getLine());
                    }
                    break;
                }
                visit(content.statements().statement(i));
            }
        }
        return null;
    }

    @Override
    public Void visitor_exp(C2105152Parser.exp content) {
        if (content.ASSIGNOP() != null) {
            if (content.variable().LTHIRD() != null) {
                String varName = content.variable().ID().getText();
                SymbolInfo var = symbolTable.lookup(varName);
                
                if (var == null) {
                    parent.addError("Variable " + varName + " not found", content.start.getLine());
                    return null;
                }
                if (!var.isArr) {
                    parent.addError("Variable " + varName + " is not an array", content.start.getLine());
                    return null;
                }
                
                visit(content.variable().expression());
                write_assmbly.add("\tMOV SI, AX");
                write_assmbly.add("\tSHL SI, 1");
                write_assmbly.add("\tPUSH SI");
                
                visit(content.logic_expression());
                write_assmbly.add("\tPOP SI");
                
                String baseAddr = var.globalScope ? 
                    "OFFSET " + var.name : 
                    "[BP" + (var.memoryStack >= 0 ? "+" : "") + var.memoryStack + "]";
                write_assmbly.add("\tMOV BX, " + baseAddr);
                write_assmbly.add("\tMOV [BX + SI], AX");
            } else {
                String varName = content.variable().ID().getText();
                SymbolInfo var = symbolTable.lookup(varName);
                
                if (var == null) {
                    parent.addError("Variable " + varName + " not found", content.start.getLine());
                    return null;
                }
                if (var.isArr) {
                    parent.addError("Cannot assign to array " + varName + " without index", content.start.getLine());
                    return null;
                }
                
                visit(content.logic_expression());
                
                String addr = var.globalScope ? 
                    var.name : 
                    "[BP" + (var.memoryStack >= 0 ? "+" : "") + var.memoryStack + "]";
                write_assmbly.add("\tMOV " + addr + ", AX");
            }
        } else {
            visit(content.logic_expression());
        }
        return null;
    }

    @Override
    public Void visitor_logic_exp(C2105152Parser.logic_exp content) {
        if (content.LOGICOP() != null) {
            String endLabel = label();
            String op = content.LOGICOP().getText();
            
            visit(content.rel_expression(0));
            write_assmbly.add("\tCMP AX, 0");
            
            if (op.equals("&&")) {
                write_assmbly.add("\tJE " + endLabel);
                visit(content.rel_expression(1));
                write_assmbly.add("\tCMP AX, 0");
                write_assmbly.add("\tJE " + endLabel);
                write_assmbly.add("\tMOV AX, 1");
            } else if (op.equals("||")) {
                String trueLabel = label();
                write_assmbly.add("\tJNE " + trueLabel);
                visit(content.rel_expression(1));
                write_assmbly.add("\tCMP AX, 0");
                write_assmbly.add("\tJNE " + trueLabel);
                write_assmbly.add("\tMOV AX, 0");
                write_assmbly.add("\tJMP " + endLabel);
                write_assmbly.add(trueLabel + ":");
                write_assmbly.add("\tMOV AX, 1");
            }
            write_assmbly.add(endLabel + ":");
        } else {
            visit(content.rel_expression(0));
        }
        return null;
    }

    @Override
    public Void visitor_rel_exp(C2105152Parser.rep_exp content) {
        if (content.RELOP() != null) {
            String op = content.RELOP().getText();
            
            visit(content.simple_expression(0));
            write_assmbly.add("\tPUSH AX");
            visit(content.simple_expression(1));
            write_assmbly.add("\tMOV BX, AX");
            write_assmbly.add("\tPOP AX");
            write_assmbly.add("\tCMP AX, BX");
            
            String trueLabel = label();
            String endLabel = label();
            
            switch (op) {
                case "==": 
                    write_assmbly.add("\tJE " + trueLabel);
                    break;
                case "!=": 
                    write_assmbly.add("\tJNE " + trueLabel);
                    break;
                case "<": 
                    write_assmbly.add("\tJL " + trueLabel);
                    break;
                case ">": 
                    write_assmbly.add("\tJG " + trueLabel);
                    break;
                case "<=": 
                    write_assmbly.add("\tJLE " + trueLabel);
                    break;
                case ">=": 
                    write_assmbly.add("\tJGE " + trueLabel);
                    break;
                default:
                    parent.addError("Unknown relational operator: " + op, content.start.getLine());
                    break;
            }
            
            write_assmbly.add("\tMOV AX, 0");
            write_assmbly.add("\tJMP " + endLabel);
            write_assmbly.add(trueLabel + ":");
            write_assmbly.add("\tMOV AX, 1");
            write_assmbly.add(endLabel + ":");
        } else {
            visit(content.simple_expression(0));
        }
        return null;
    }

    @Override
    public Void visitor_simple_exp(C2105152Parser.simple_exp content) {
        visit(content.term(0));
        
        for (int i = 0; i < content.ADDOP().size(); i++) {
            String op = content.ADDOP(i).getText();
            write_assmbly.add("\tPUSH AX");
            visit(content.term(i + 1));
            write_assmbly.add("\tMOV BX, AX");
            write_assmbly.add("\tPOP AX");
            
            if (op.equals("+")) {
                write_assmbly.add("\tADD AX, BX");
            } else if (op.equals("-")) {
                write_assmbly.add("\tSUB AX, BX");
            } else {
                parent.addError("Unknown additive operator: " + op, content.start.getLine());
            }
        }
        return null;
    }

    @Override
    public Void visitor_term(C2105152Parser.term content) {
        visit(content.unary_expression(0));
        
        for (int i = 0; i < content.MULOP().size(); i++) {
            String op = content.MULOP(i).getText();
            write_assmbly.add("\tPUSH AX");
            visit(content.unary_expression(i + 1));
            write_assmbly.add("\tMOV BX, AX");
            write_assmbly.add("\tPOP AX");
            
            switch (op) {
                case "*":
                    write_assmbly.add("\tMUL BX");
                    break;
                case "/":
                    write_assmbly.add("\tCMP BX, 0");
                    write_assmbly.add("\tXOR DX, DX");
                    write_assmbly.add("\tDIV BX");
                    break;
                case "%":
                    write_assmbly.add("\tCMP BX, 0");
                    write_assmbly.add("\tXOR DX, DX");
                    write_assmbly.add("\tDIV BX");
                    write_assmbly.add("\tMOV AX, DX");
                    break;
                default:
                    parent.addError("Unknown multiplicative operator: " + op, content.start.getLine());
                    break;
            }
        }
        return null;
    }

    @Override
    public Void visitor_unary_exp(C2105152Parser.unary_exp content) {
        if (content.ADDOP() != null) {
            String op = content.ADDOP().getText();
            visit(content.unary_expression());
            
            if (op.equals("-")) {
                write_assmbly.add("\tNEG AX");
            }
        } else if (content.NOT() != null) {
            visit(content.unary_expression());
            write_assmbly.add("\tCMP AX, 0");
            
            String trueLabel = label();
            String endLabel = label();
            write_assmbly.add("\tJE " + trueLabel);
            write_assmbly.add("\tMOV AX, 0");
            write_assmbly.add("\tJMP " + endLabel);
            write_assmbly.add(trueLabel + ":");
            write_assmbly.add("\tMOV AX, 1");
            write_assmbly.add(endLabel + ":");
        } else {
            visit(content.factor());
        }
        return null;
    }

    @Override
    public Void visitor_factor(C2105152Parser.factor content) {
        if (content.CONST_INT() != null) {
            String value = content.CONST_INT().getText();
            write_assmbly.add("\tMOV AX, " + value);
            
        } else if (content.variable() != null && content.variable().LTHIRD() != null) {
            String varName = content.variable().ID().getText();
            SymbolInfo var = symbolTable.lookup(varName);
            
            if (var == null) {
                parent.addError("Variable " + varName + " not found", content.start.getLine());
                return null;
            }
            if (!var.isArr) {
                parent.addError("Variable " + varName + " is not an array", content.start.getLine());
                return null;
            }
            
            visit(content.variable().expression());
            write_assmbly.add("\tMOV SI, AX");
            write_assmbly.add("\tSHL SI, 1");
            
            String baseAddr = var.globalScope ? 
                "OFFSET " + var.name : 
                "[BP" + (var.memoryStack >= 0 ? "+" : "") + var.memoryStack + "]";
            write_assmbly.add("\tMOV BX, " + baseAddr);
            
            if (content.INCOP() != null) {
                write_assmbly.add("\tMOV AX, [BX + SI]");
                write_assmbly.add("\tINC WORD PTR [BX + SI]");
            } else if (content.DECOP() != null) {
                write_assmbly.add("\tMOV AX, [BX + SI]");
                write_assmbly.add("\tDEC WORD PTR [BX + SI]");
            } else {
                write_assmbly.add("\tMOV AX, [BX + SI]");
            }
            
        } else if (content.variable() != null) {
            String varName = content.variable().ID().getText();
            SymbolInfo var = symbolTable.lookup(varName);
            
            if (var == null) {
                parent.addError("Variable " + varName + " not found", content.start.getLine());
                return null;
            }
            if (var.isArr) {
                parent.addError("Array " + varName + " requires index", content.start.getLine());
                return null;
            }
            
            String addr = var.globalScope ? 
                var.name : 
                "[BP" + (var.memoryStack >= 0 ? "+" : "") + var.memoryStack + "]";
            
            if (content.INCOP() != null) {
                write_assmbly.add("\tMOV AX, " + addr);
                write_assmbly.add("\tINC WORD PTR " + addr);
            } else if (content.DECOP() != null) {
                write_assmbly.add("\tMOV AX, " + addr);
                write_assmbly.add("\tDEC WORD PTR " + addr);
            } else {
                write_assmbly.add("\tMOV AX, " + addr);
            }
            
        } else if (content.ID() != null && content.LPAREN() != null) {
            String funcName = content.ID().getText();
            
            if (content.argument_list() != null) {
                List<C2105152Parser.logic_exp> args = content.argument_list().logic_expression();
                
                for (int i = args.size() - 1; i >= 0; i--) {
                    visit(args.get(i));
                    write_assmbly.add("\tPUSH AX");
                }
            }
            
            write_assmbly.add("\tCALL " + funcName);
            
        } else if (content.LPAREN() != null) {
            visit(content.expression());
        } else {
            parent.addError("Unrecognized factor type", content.start.getLine());
        }
        return null;
    }

    @Override
    public Void visitor_stat(C2105152Parser.stat content) {
        if (returnEncountered) {
            return null;
        }
        
        if (content.PRINTLN() != null) {
            String varName = content.ID().getText();
            SymbolInfo var = symbolTable.lookup(varName);
            
            if (var == null) {
                parent.addError("Variable " + varName + " not found", content.start.getLine());
                return null;
            }
            if (var.isArr) {
                parent.addError("Cannot print array " + varName + " without index", content.start.getLine());
                return null;
            }
            
            String addr = var.globalScope ? 
                var.name : 
                "[BP" + (var.memoryStack >= 0 ? "+" : "") + var.memoryStack + "]";
            write_assmbly.add("\tMOV AX, " + addr);
            write_assmbly.add("\tCALL print_output");
            write_assmbly.add("\tCALL new_line");
            
        } else if (content.FOR() != null) {
            String startLabel = label();
            String endLabel = label();
            
            visit(content.expression_statement(0));
            
            write_assmbly.add(startLabel + ":");
            
            visit(content.expression_statement(1));
            write_assmbly.add("\tCMP AX, 0");
            write_assmbly.add("\tJE " + endLabel);
            
            visit(content.statement(0));
            
            if (!returnEncountered) {
                visit(content.expression());
                write_assmbly.add("\tJMP " + startLabel);
            }
            
            write_assmbly.add(endLabel + ":");
            
        } else if (content.WHILE() != null) {
            String startLabel = label();
            String endLabel = label();
            
            write_assmbly.add(startLabel + ":");
            
            visit(content.expression());
            write_assmbly.add("\tCMP AX, 0");
            write_assmbly.add("\tJE " + endLabel);
            
            visit(content.statement(0));
            
            if (!returnEncountered) {
                write_assmbly.add("\tJMP " + startLabel);
            }
            
            write_assmbly.add(endLabel + ":");
            
        } else if (content.IF() != null) {
            String elseLabel = label();
            String endLabel = content.ELSE() != null ? label() : elseLabel;
            
            visit(content.expression());
            write_assmbly.add("\tCMP AX, 0");
            write_assmbly.add("\tJE " + elseLabel);
            
            visit(content.statement(0));
            boolean returnInIf = returnEncountered;
            
            if (content.ELSE() != null) {
                if (!returnInIf) {
                    write_assmbly.add("\tJMP " + endLabel);
                }
                write_assmbly.add(elseLabel + ":");
                returnEncountered = false;
                visit(content.statement(1));
                boolean returnInElse = returnEncountered;
                
                returnEncountered = returnInIf && returnInElse;
                write_assmbly.add(endLabel + ":");
            } else {
                write_assmbly.add(elseLabel + ":");
                returnEncountered = false;
            }
            
        } else if (content.RETURN() != null && content.expression() != null) {
            visit(content.expression());
            write_assmbly.add("\tADD SP, 100");
            write_assmbly.add("\tMOV SP, BP");
            write_assmbly.add("\tPOP BP");
            write_assmbly.add("\tRET " + (currentParamCount * 2));
            returnEncountered = true;
            
        } else if (content.RETURN() != null) {
            write_assmbly.add("\tADD SP, 100");
            write_assmbly.add("\tMOV SP, BP");
            write_assmbly.add("\tPOP BP");
            write_assmbly.add("\tRET " + (currentParamCount * 2));
            returnEncountered = true;
            
        } else {
            return super.visitor_stat(content);
        }
        return null;
    }
}
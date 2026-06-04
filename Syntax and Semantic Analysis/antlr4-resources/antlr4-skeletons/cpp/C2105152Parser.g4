parser grammar C2105152Parser;

options {
    tokenVocab = C2105152Lexer;
}

@parser::header {
    #include <bits/stdc++.h>
    #include "C2105152Lexer.h"
    #include "2105152_symbol_table.hpp"
    using namespace std;

    extern ofstream ParserLog;
    extern ofstream errorFile;
    extern int error_count;
    extern void logError(int line, const string& message);
    extern SymbolTable symbolTable;
}


@parser::members {
    void writeToParserLog(const string msg) {
        if (ParserLog.is_open()) {
            ParserLog << msg << endl;
            ParserLog.flush();
        } else {
            cerr << "Failed to write to ParserLog." << endl;
        }
    }

    type stringToType(const string& typeStr) {
    if (typeStr == "int") return type::INT;
    if (typeStr == "float") return type::FLOAT;
    if (typeStr == "void") return type::VOID;
    logError(-1, "Unknown type: " + typeStr);
    return type::INT;
}
}



start
    : program
      {
          ostringstream logStream;
          logStream << "Line " << $program.lineNo <<": start : program\n"<<endl;
          logStream<< symbolTable.printAllScopes();
          logStream << "Total number of lines: " << $program.lineNo << endl;
          logStream << "Total number of errors: " << error_count << endl;
         

          writeToParserLog(logStream.str());
      }
    ;




program returns [string nameLine, int lineNo]
    : p=program u=unit {
        $nameLine = $p.nameLine + "\n" + $u.nameLine;
        $lineNo = $u.lineNo;

        ostringstream logStream;
        
        logStream << "Line " << $u.lineNo <<": program : program unit\n\n" <<  endl;
        logStream << $p.nameLine << endl;
        logStream << $u.nameLine << endl;

        writeToParserLog(logStream.str());
    }
    | u=unit {
        $nameLine = $u.nameLine;
        $lineNo = $u.lineNo;

        ostringstream logStream;
       
        logStream << "Line " << $u.lineNo<<": program : unit\n\n" << endl;
        logStream << $u.nameLine << endl;
   

        writeToParserLog(logStream.str());
    }
    ;

    
unit returns [string nameLine, int lineNo]
    : vd=var_declaration {
        $nameLine = $vd.nameLine;
        $lineNo = $vd.lineNo;

        ostringstream logStream;
        logStream << "Line " << $vd.lineNo << ": unit : var_declaration\n\n";
        logStream << $vd.nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    | fdec=func_declaration {
        $nameLine = $fdec.nameLine;
        $lineNo = $fdec.lineNo;

        ostringstream logStream;
        logStream << "Line " << $fdec.lineNo << ": unit : func_declaration\n\n";
        logStream << $fdec.nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    | fdef=func_definition {
        $nameLine = $fdef.nameLine;
        $lineNo = $fdef.lineNo;

        ostringstream logStream;
        logStream << "Line " << $fdef.lineNo << ": unit : func_definition\n\n";
        logStream << $fdef.nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    ;


func_declaration returns [string nameLine, int lineNo]
    : ts=type_specifier ID LPAREN pl=parameter_list RPAREN SEMICOLON {
        $nameLine = $ts.nameLine + " " + $ID->getText() + "(" + $pl.nameLine + ");";
        $lineNo = $ts.lineNo;

        ostringstream logStream;
        string name = $ID->getText();

        if (symbolTable.lookup(name)) {
            logError($lineNo, "Multiple declaration of function '" + name + "'");
        } else {
            vector<pair<string, string>> paramList = $pl.paramList;
            int paramCount = paramList.size();
            type* paramArr = new type[paramCount];

            for (int i = 0; i < paramCount; ++i) {
                const string& paramType = paramList[i].second;
                if (paramType == "int") {
                    paramArr[i] = type::INT;
                } else if (paramType == "float") {
                    paramArr[i] = type::FLOAT;
                } else if (paramType == "void") {
                    logError($lineNo, "Invalid use of 'void' in parameter list");
                }
            }

            type returnType = stringToType($ts.nameLine);
            symbolTable.insert(name, type::FUNCTION_DECLARATION, returnType, paramArr, paramCount);
        }

        logStream << "Line " << $lineNo
                  <<  ": func_declaration : type_specifier ID LPAREN parameter_list RPAREN SEMICOLON\n\n"<< $nameLine << "\n";

        writeToParserLog(logStream.str());
    }
    | ts=type_specifier ID LPAREN RPAREN SEMICOLON {
        $nameLine = $ts.nameLine + " " + $ID->getText() + "();";
        $lineNo = $ts.lineNo;

        ostringstream logStream;
        string name = $ID->getText();

        if (symbolTable.lookup(name)) {
            logError($lineNo, "Multiple declaration of function '" + name + "'");
        } else {
            type returnType = stringToType($ts.nameLine);
            symbolTable.insert(name, type::FUNCTION_DECLARATION, returnType);
        }

        logStream << "Line " << $lineNo
                  << ": func_declaration : type_specifier ID LPAREN RPAREN SEMICOLON\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;

         
func_definition returns [string nameLine, int lineNo]
    : ts=type_specifier ID LPAREN pl=parameter_list RPAREN cs=compound_statement[$pl.paramList, $pl.lineNo] {
        $nameLine = $ts.nameLine + " " + $ID->getText() + "(" + $pl.nameLine + ")" + $cs.nameLine;
        $lineNo = $cs.lineNo;

        ostringstream logStream;
        logStream << "Line " << $cs.lineNo << ": func_definition : type_specifier ID LPAREN parameter_list RPAREN compound_statement\n";
        writeToParserLog(logStream.str());

        SymbolInfo* symbolInfo = symbolTable.lookup($ID->getText());
        if (!symbolInfo)
            symbolInfo = symbolTable.lookupCurrent($ID->getText());

        type returnType = stringToType($ts.nameLine);
        int paramCount = $pl.paramList.size();
        type* paramArr = new type[paramCount];

        for (int i = 0; i < paramCount; ++i) {
            const string& paramType = $pl.paramList[i].second;
            if (paramType == "int") {
                paramArr[i] = type::INT;
            } else if (paramType == "float") {
                paramArr[i] = type::FLOAT;
            } else if (paramType == "void") {
                logError($pl.lineNo, "Void function used in parameter");
            } else {
                logError($pl.lineNo, to_string(i + 1) + "th parameter's name not given in function definition " + $ID->getText());
            }
        }

        if (symbolInfo) {
            if (symbolInfo->getType() == type::FUNCTION_DECLARATION) {
                bool matchError = false;
                type* param_dec = symbolInfo->getParamTypesArr();
                int decCount = symbolInfo->getParamCount();

                for (int i = 0; i < paramCount && i < decCount; ++i) {
                    if (param_dec[i] != paramArr[i]) {
                        matchError = true;
                        break;
                    }
                }

                if (symbolInfo->getReturnType() != returnType) {
                    logError($ts.lineNo, "Return type mismatch with function declaration in function " + $ID->getText());
                } else if (decCount != paramCount) {
                    logError($ts.lineNo, "Total number of arguments mismatch with declaration in " + $ID->getText());
                } else if (matchError) {
                    logError($ts.lineNo, "Parameter mismatch with function declaration in function " + $ID->getText());
                } else {
                    symbolTable.insert($ID->getText(), type::FUNCTION, returnType, paramArr, paramCount);
                }
            } else {
                logError($ts.lineNo, "Multiple declaration of " + $ID->getText());
            }
        } else {
            bool fineError = true;
            for (int i = 0; i < paramCount; ++i) {
                if ($pl.paramList[i].first == "") {
                    fineError = false;
                    logError($pl.lineNo, to_string(i + 1) + "th parameter's name not given in function definition " + $ID->getText());
                    break;
                }
            }
            if (fineError)
                symbolTable.insert($ID->getText(), type::FUNCTION, returnType, paramArr, paramCount);
        }
        writeToParserLog($nameLine + "\n");
    }
    | ts=type_specifier ID LPAREN RPAREN cs=compound_statement[vector<pair<string, string>>(), $ID->getLine()] {
        $nameLine = $ts.nameLine + " " + $ID->getText() + "()" + $cs.nameLine;
        $lineNo = $cs.lineNo;

        SymbolInfo* symbolInfo = symbolTable.lookup($ID->getText());
        if (!symbolInfo)
            symbolInfo = symbolTable.lookupCurrent($ID->getText());

        type returnType = stringToType($ts.nameLine);

        if (symbolInfo) {
            if (symbolInfo->getType() == type::FUNCTION_DECLARATION) {
                int decCount = symbolInfo->getParamCount();
                if (symbolInfo->getReturnType() != returnType) {
                    logError($ts.lineNo, "Return type mismatch with function declaration in function " + $ID->getText());
                } else if (decCount != 0) {
                    logError($ts.lineNo, "Total number of arguments mismatch with declaration in " + $ID->getText());
                } else {
                    symbolTable.insert($ID->getText(), type::FUNCTION, returnType, nullptr, 0);
                }
            } else {
                logError($ts.lineNo, "Multiple declaration of " + $ID->getText());
            }
        } else {
            symbolTable.insert($ID->getText(), type::FUNCTION, returnType, nullptr, 0);
        }
        ostringstream logStream;
        logStream << "Line " << $cs.lineNo << ": func_definition : type_specifier ID LPAREN RPAREN compound_statement\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;

parameter_list returns [string nameLine, int lineNo, vector<pair<string, string>> paramList]
    : pl=parameter_list COMMA ts=type_specifier ID {
        $nameLine = $pl.nameLine + "," + $ts.nameLine + " " + $ID->getText();
        $lineNo = $ts.lineNo;
        $paramList = $pl.paramList;
        // checking for duplicate parameter names
        for(const auto& param : $paramList) {
            if (param.first == $ID->getText()) {
                logError($lineNo, "Multiple declaration of " + $ID->getText() + " in parameter");
            }
        }
        $paramList.push_back(make_pair($ID->getText(), $ts.nameLine));
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": parameter_list : parameter_list COMMA type_specifier ID\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | pl=parameter_list COMMA ts=type_specifier {
        $nameLine = $pl.nameLine + "," + $ts.nameLine;
        $lineNo = $ts.lineNo;
        $paramList = $pl.paramList;
        $paramList.push_back(make_pair("", $ts.nameLine));
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": parameter_list : parameter_list COMMA type_specifier\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | ts=type_specifier ID {
        $nameLine = $ts.nameLine + " " + $ID->getText();
        $lineNo = $ts.lineNo;
        $paramList = vector<pair<string, string>>();
        $paramList.push_back(make_pair($ID->getText(), $ts.nameLine));
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": parameter_list : type_specifier ID\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | ts=type_specifier {
        $nameLine = $ts.nameLine;
        $lineNo = $ts.lineNo;
        $paramList = vector<pair<string, string>>();
        $paramList.push_back(make_pair("", $ts.nameLine));
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": parameter_list : type_specifier\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | . {

        logError(getCurrentToken()->getLine(), "syntax error in parameter list");

        //recover();

    }
    ;

compound_statement[vector<pair<string, string>> paramList, int lineNo_] returns [string nameLine, int lineNo]
    : {
        symbolTable.enterScope();
        for(const auto& param : $paramList) {
            if (param.first != "" && symbolTable.lookupCurrent(param.first)) {
                logError(lineNo_, "Multiple declaration of " + param.first + " in parameter");
            } else if (param.first != "") {
                type paramType = stringToType(param.second);
                if(paramType == type::VOID) {
                    logError(lineNo_, "Variable type cannot be void");
                } else {
                    symbolTable.insert(param.first, paramType);
                }
            }
        }
    } 
    LCURL s=statements RCURL {
        $nameLine = "{\n" + $s.nameLine + "\n}\n";
        $lineNo = $RCURL->getLine();
        writeToParserLog("Line " + to_string($RCURL->getLine()) + ": compound_statement : LCURL statements RCURL\n\n" + $nameLine + "");
        writeToParserLog(symbolTable.printAllScopes());
        symbolTable.exitScope();
    }
    | LCURL RCURL {
        $nameLine = "{}\n";
        $lineNo = $LCURL->getLine();
        writeToParserLog("Line " + to_string($LCURL->getLine()) + ": compound_statement : LCURL RCURL\n\n" + $nameLine + "\n");
        symbolTable.exitScope();
    }
    ;
        
var_declaration returns [string nameLine, int lineNo]
    : ts=type_specifier dl=declaration_list SEMICOLON {
        $nameLine = $ts.nameLine + " " + $dl.nameLine + ";";
        $lineNo = $ts.lineNo;

        ostringstream logStream;
        logStream << "Line " << $ts.lineNo << ": var_declaration : type_specifier declaration_list SEMICOLON\n";

        for (const auto& var : $dl.var_list) {
            string var_name = var.first;
            string var_type = var.second;
            if (symbolTable.lookupCurrent(var_name)) {
                logError($lineNo, "Multiple declaration of '" + var_name + "'");
            } else {
                if (var_type == "") {
                    type baseType = stringToType($ts.nameLine);
                    if (baseType == type::VOID) {
                        logError($lineNo, "Variable type cannot be void");
                    } else {
                        symbolTable.insert(var_name, baseType);
                    }
                } else if (var_type == "array") {
                    type baseType = stringToType($ts.nameLine);
                    if (baseType == type::VOID) {
                        logError($lineNo, "Variable type cannot be void");
                    } else if (baseType == type::INT) {
                        symbolTable.insert(var_name, type::INT_ARRAY);
                    } else if (baseType == type::FLOAT) {
                        symbolTable.insert(var_name, type::FLOAT_ARRAY);
                    }
                }
            }
        }
        logStream << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;

type_specifier returns [string nameLine, int lineNo]
    : INT {
        $nameLine = $INT->getText();
        $lineNo = $INT->getLine();
        ostringstream logStream;
        logStream << "Line " << $INT->getLine() << ": type_specifier : INT\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | FLOAT {
        $nameLine = $FLOAT->getText();
        $lineNo = $FLOAT->getLine();
        ostringstream logStream;
        logStream << "Line " << $FLOAT->getLine() << ": type_specifier : FLOAT\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | VOID {
        $nameLine = $VOID->getText();
        $lineNo = $VOID->getLine();
        ostringstream logStream;
        logStream << "Line " << $VOID->getLine() << ": type_specifier : VOID\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;
        
declaration_list returns [string nameLine, vector<pair<string, string>> var_list]
    : dl=declaration_list COMMA ID {
        $nameLine = $dl.nameLine + "," + $ID->getText();
        $var_list = $dl.var_list;
        $var_list.push_back(make_pair($ID->getText(), ""));
        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": declaration_list : declaration_list COMMA ID\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | dl=declaration_list COMMA ID LTHIRD CONST_INT RTHIRD {
        $nameLine = $dl.nameLine + "," + $ID->getText() + "[" + $CONST_INT->getText() + "]";
        $var_list = $dl.var_list;
        $var_list.push_back(make_pair($ID->getText(), "array"));
        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": declaration_list : declaration_list COMMA ID LTHIRD CONST_INT RTHIRD\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | ID {
        $nameLine = $ID->getText();
        $var_list = vector<pair<string, string>>();
        $var_list.push_back(make_pair($ID->getText(), ""));
        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": declaration_list : ID\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | ID LTHIRD CONST_INT RTHIRD {
        $nameLine = $ID->getText() + "[" + $CONST_INT->getText() + "]";
        $var_list = vector<pair<string, string>>();
        $var_list.push_back(make_pair($ID->getText(), "array"));
        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": declaration_list : ID LTHIRD CONST_INT RTHIRD\n\n"
                  << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | . {

        logError(getCurrentToken()->getLine(), "syntax error, unexpected ADDOP, expecting RPAREN or COMMA");
    }
    ;
statements returns [string nameLine, int lineNo]
    : s=statement {
        $nameLine = $s.nameLine;
        $lineNo = $s.lineNo;
        ostringstream logStream;
        logStream << "Line " << $s.lineNo << ": statements : statement\n\n" << $nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    | st=statements s=statement {
        $nameLine = $st.nameLine + "\n" + $s.nameLine;
        $lineNo = $s.lineNo;
        ostringstream logStream;
        logStream << "Line " << $s.lineNo << ": statements : statements statement\n\n" << $nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    ;
       
statement returns [string nameLine, int lineNo]
    : vd=var_declaration {
        $nameLine = $vd.nameLine;
        $lineNo = $vd.lineNo;
        ostringstream logStream;
        logStream << "Line " << $vd.lineNo << ": statement : var_declaration\n\n" << $vd.nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    | es=expression_statement {
        $nameLine = $es.nameLine;
        $lineNo = $es.lineNo;
        ostringstream logStream;
        logStream << "Line " << $es.lineNo << ": statement : expression_statement\n\n" << $es.nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    | cs=compound_statement[vector<pair<string, string>>(), 0] {
        $nameLine = $cs.nameLine;
        $lineNo = $cs.lineNo;
        ostringstream logStream;
        logStream << "Line " << $cs.lineNo << ": statement : compound_statement\n\n" << $cs.nameLine << "";
        writeToParserLog(logStream.str());
    }
    | FOR LPAREN es1=expression_statement es2=expression_statement e=expression RPAREN s=statement {
        $nameLine = "for(" + $es1.nameLine + $es2.nameLine + $e.nameLine + ")" + $s.nameLine;
        $lineNo = $FOR->getLine();
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": statement : FOR LPAREN expression_statement expression_statement expression RPAREN statement\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | IF LPAREN e=expression RPAREN s=statement {
        $nameLine = "if (" + $e.nameLine + ")" + $s.nameLine;
        $lineNo = $IF->getLine();
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": statement : IF LPAREN expression RPAREN statement\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
        if ($e.returnType == type::VOID) {
            logError($lineNo, "Void function used in expression");
        }
    }
    | IF LPAREN e=expression RPAREN s1=statement ELSE s2=statement {
        $nameLine = "if (" + $e.nameLine + ")" + $s1.nameLine + "else\n" + $s2.nameLine;
        $lineNo = $IF->getLine();
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": statement : IF LPAREN expression RPAREN statement ELSE statement\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
        if ($e.returnType == type::VOID) {
            logError($lineNo, "Void function used in expression");
        }
    }
    | WHILE LPAREN e=expression RPAREN s=statement {
        $nameLine = "while (" + $e.nameLine + ")" + $s.nameLine;
        $lineNo = $WHILE->getLine();
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": statement : WHILE LPAREN expression RPAREN statement\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
        if ($e.returnType == type::VOID) {
            logError($lineNo, "Void function used in expression");
        }
    }
    | PRINTLN LPAREN ID RPAREN SEMICOLON {
        $nameLine = "println(" + $ID->getText() + ");";
        $lineNo = $PRINTLN->getLine();
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": statement : PRINTLN LPAREN ID RPAREN SEMICOLON\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | RETURN e=expression SEMICOLON {
        $nameLine = "return " + $e.nameLine + ";";
        $lineNo = $RETURN->getLine();
        if ($e.returnType == type::VOID) {
            logError($lineNo, "Void function used in expression");
        }
        ostringstream logStream;
        logStream << "Line " << $lineNo << ": statement : RETURN expression SEMICOLON\n\n" << $nameLine << "\n\n";
        writeToParserLog(logStream.str());
    }
    | ls=label_statement {
                $nameLine = $ls.nameLine;
                $lineNo = $ls.lineNo;
                ostringstream logStream;
                logStream << "Line " << $ls.lineNo << ": statement : label_statement\n\n" << $ls.nameLine << "\n";
                writeToParserLog(logStream.str());
            }
    | gs=goto_statement {
                $nameLine = $gs.nameLine;
                $lineNo = $gs.lineNo;
                ostringstream logStream;
                logStream << "Line " << $gs.lineNo << ": statement : goto_statement\n\n" << $gs.nameLine << "\n";
                writeToParserLog(logStream.str());
            }
            
    ;
      
expression_statement returns [string nameLine, int lineNo]
    : SEMICOLON {
        $nameLine = ";";
        $lineNo = $SEMICOLON->getLine();
        ostringstream logStream;
        logStream << "Line " << $SEMICOLON->getLine() << ": expression_statement : SEMICOLON\n\n;\n";
        writeToParserLog(logStream.str());
    }
    | e=expression SEMICOLON {
        $nameLine = $e.nameLine + ";";
        $lineNo = $e.lineNo;
        ostringstream logStream;
        logStream << "Line " << $e.lineNo << ": expression_statement : expression SEMICOLON\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;
      
variable returns [string nameLine, int lineNo, type returnType]
    : ID {
        $nameLine = $ID->getText();
        $lineNo = $ID->getLine();

        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": variable : ID\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());

        SymbolInfo* symbolInfo = symbolTable.lookup($ID->getText());
        if (!symbolInfo) {
            logError($ID->getLine(), "Undeclared variable " + $ID->getText());
            $returnType = type::NOT_FOUND;
        } else if (symbolInfo->getType() == type::INT_ARRAY || symbolInfo->getType() == type::FLOAT_ARRAY) {
            logError($ID->getLine(), "Type mismatch, " + $ID->getText() + " is an array");
            $returnType = symbolInfo->getType();
        } else {
            $returnType = symbolInfo->getType();
        }
    }
    | ID LTHIRD e=expression RTHIRD {
        $nameLine = $ID->getText() + "[" + $e.nameLine + "]";
        $lineNo = $ID->getLine();

        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": variable : ID LTHIRD expression RTHIRD\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());

        SymbolInfo* symbolInfo = symbolTable.lookup($ID->getText());
        if (!symbolInfo) {
            logError($ID->getLine(), "Undeclared variable " + $ID->getText());
            $returnType = type::NOT_FOUND;
        } else {
            type variableType = symbolInfo->getType();
            if (variableType == type::INT_ARRAY) {
                $returnType = type::INT;
            } else if (variableType == type::FLOAT_ARRAY) {
                $returnType = type::FLOAT;
            } else {
                logError($ID->getLine(), $ID->getText() + " not an array");
                $returnType = type::NOT_FOUND;
            }
            if ($e.returnType != type::INT) {
                logError($ID->getLine(), "Expression inside third brackets not an integer");
            }
        }
    }
    ;
     
expression returns [string nameLine, int lineNo, type returnType]
    : le=logic_expression {
        $nameLine = $le.nameLine;
        $lineNo = $le.lineNo;
        $returnType = $le.returnType;

        ostringstream logStream;
        logStream << "Line " << $le.lineNo << ": expression : logic_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | v=variable ASSIGNOP le=logic_expression {
        $nameLine = $v.nameLine + "=" + $le.nameLine;
        $lineNo = $v.lineNo;

        ostringstream logStream;
        logStream << "Line " << $v.lineNo << ": expression : variable ASSIGNOP logic_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());

        if ($v.returnType == type::NOT_FOUND || $le.returnType == type::NOT_FOUND) {
            $returnType = type::NOT_FOUND;
        } else if ($le.returnType == type::VOID) {
            logError($v.lineNo, "Void function used in expression");
            $returnType = type::NOT_FOUND;
        } else if ($v.returnType == type::INT_ARRAY || $v.returnType == type::FLOAT_ARRAY) {
            logError($v.lineNo, "Type mismatch, " + $v.nameLine + " is an array");
            $returnType = $v.returnType;
        } else if ($v.returnType == type::FLOAT && $le.returnType == type::INT) {
            $returnType = type::FLOAT;             // allowing  int to float conversion
        } else if ($v.returnType != $le.returnType) {
            logError($v.lineNo, "Type Mismatch");
            $returnType = $v.returnType;
        } else {
            $returnType = $v.returnType;
        }
    }
     | . {

        logError(getCurrentToken()->getLine(), "syntax error, unexpected ASSIGNOP");

        //recover();

    }
    ;
            
logic_expression returns [string nameLine, int lineNo, type returnType]
    : re=rel_expression {
        $nameLine = $re.nameLine;
        $lineNo = $re.lineNo;
        $returnType = $re.returnType;

        ostringstream logStream;
        logStream << "Line " << $re.lineNo << ": logic_expression : rel_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | re1=rel_expression LOGICOP re2=rel_expression {
        $nameLine = $re1.nameLine + $LOGICOP->getText() + $re2.nameLine;
        $lineNo = $LOGICOP->getLine();
        $returnType = type::INT;

        ostringstream logStream;
        logStream << "Line " << $LOGICOP->getLine() << ": logic_expression : rel_expression LOGICOP rel_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }    
    ;
            
rel_expression returns [string nameLine, int lineNo, type returnType]
    : se=simple_expression {
        $nameLine = $se.nameLine;
        $lineNo = $se.lineNo;
        $returnType = $se.returnType;

        ostringstream logStream;
        logStream << "Line " << $se.lineNo << ": rel_expression : simple_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | se1=simple_expression RELOP se2=simple_expression {
        $nameLine = $se1.nameLine + $RELOP->getText() + $se2.nameLine;
        $lineNo = $RELOP->getLine();
        $returnType = type::INT;

        ostringstream logStream;
        logStream << "Line " << $RELOP->getLine() << ": rel_expression : simple_expression RELOP simple_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;
                
simple_expression returns [string nameLine, int lineNo, type returnType]
    : t=term {
        $nameLine = $t.nameLine;
        $lineNo = $t.lineNo;
        $returnType = $t.returnType;

        ostringstream logStream;
        logStream << "Line " << $t.lineNo << ": simple_expression : term\n\n" << $t.nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | se=simple_expression ADDOP t=term {
        $nameLine = $se.nameLine + $ADDOP->getText() + $t.nameLine;
        $lineNo = $se.lineNo;
        if($se.returnType == type::FLOAT || $t.returnType == type::FLOAT)
            $returnType = type::FLOAT;
        else if($se.returnType == type::INT || $t.returnType == type::INT)
            $returnType = type::INT;
        else
            $returnType = type::NOT_FOUND;

        ostringstream logStream;
        logStream << "Line " << $t.lineNo << ": simple_expression : simple_expression ADDOP term\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;
                    
term returns [string nameLine, int lineNo, type returnType]
    : ue=unary_expression {
        $nameLine = $ue.nameLine;
        $lineNo = $ue.lineNo;
        $returnType = $ue.returnType;

        ostringstream logStream;
        logStream << "Line " << $ue.lineNo << ": term : unary_expression\n\n" << $ue.nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | t=term MULOP ue=unary_expression {
        $nameLine = $t.nameLine + $MULOP->getText() + $ue.nameLine;
        $lineNo = $MULOP->getLine();

        ostringstream logStream;
        logStream << "Line " << $MULOP->getLine() << ": term : term MULOP unary_expression\n";

        if($ue.returnType == type::VOID) {
            logError($MULOP->getLine(), "Void function used in expression");
            $returnType = type::VOID;
        } else if($MULOP->getText() == "%") {
            if($t.returnType != type::INT || $ue.returnType != type::INT) {
                logError($MULOP->getLine(), "Non-Integer operand on modulus operator");
            } else if($ue.nameLine == "0") {
                logError($MULOP->getLine(), "Modulus by Zero");
            }
            $returnType = type::INT;
        } else if($MULOP->getText() == "*" || $MULOP->getText() == "/") {
            if($t.returnType == type::INT && $ue.returnType == type::INT) {
                $returnType = type::INT;
            } else if($t.returnType == type::FLOAT || $ue.returnType == type::FLOAT) {
                $returnType = type::FLOAT;
            } else {
                $returnType = type::NOT_FOUND;
            }
        } else {
            $returnType = type::NOT_FOUND;
        }

        logStream << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;

unary_expression returns [string nameLine, int lineNo, type returnType]
    : ADDOP u=unary_expression {
        $nameLine = $ADDOP->getText() + $u.nameLine;
        $lineNo = $ADDOP->getLine();
        $returnType = $u.returnType;

        ostringstream logStream;
        logStream << "Line " << $ADDOP->getLine() << ": unary_expression : ADDOP unary_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    } 
    | NOT u=unary_expression {
        $nameLine = $NOT->getText() + $u.nameLine;
        $lineNo = $NOT->getLine();
        $returnType = $u.returnType;

        ostringstream logStream;
        logStream << "Line " << $NOT->getLine() << ": unary_expression : NOT unary_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | f=factor {
        $nameLine = $f.nameLine;
        $lineNo = $f.lineNo;
        $returnType = $f.returnType;

        ostringstream logStream;
        logStream << "Line " << $f.lineNo << ": unary_expression : factor\n\n" << $f.nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;
factor returns [string nameLine, int lineNo, type returnType]
    : v=variable {
        $nameLine = $v.nameLine;
        $lineNo = $v.lineNo;
        $returnType = $v.returnType;

        ostringstream logStream;
        logStream << "Line " << $v.lineNo << ": factor : variable\n\n" << $v.nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | ID LPAREN a=argument_list RPAREN {
        $nameLine = $ID->getText() + "(" + $a.nameLine + ")";
        $lineNo = $ID->getLine();

        ostringstream logStream;
        logStream << "Line " << $ID->getLine() << ": factor : ID LPAREN argument_list RPAREN\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());

        SymbolInfo *symbolInfo = symbolTable.lookup($ID->getText());
        if(symbolInfo == NULL || (symbolInfo->getType() != type::FUNCTION && symbolInfo->getType() != type::FUNCTION_DECLARATION)) {
            // logError($ID->getLine(), "Undeclared function " + $ID->getText());
            $returnType = type::NOT_FOUND;
        } else {
            vector<type> paramTypes = symbolInfo->getParamTypes();
            if(symbolInfo->getParamCount() != $a.argType.size()) {
                // skiping argument count error to avoid extra error
            } else {
                for(size_t i = 0; i < $a.argType.size(); i++) {
                    if($a.argType[i] == type::INT_ARRAY || $a.argType[i] == type::FLOAT_ARRAY) {
                        logError($ID->getLine(), "Type mismatch, " + $a.nameLine + " is an array");
                        break;
                    } else if(paramTypes[i] != $a.argType[i]) {
                        // skipping other type mismatches to avoid extra errors
                    }
                }
            }
            $returnType = symbolInfo->getReturnType();
        }
    }
    | LPAREN e=expression RPAREN {
        $nameLine = "(" + $e.nameLine + ")";
        $lineNo = $LPAREN->getLine();
        $returnType = $e.returnType;

        ostringstream logStream;
        logStream << "Line " << $LPAREN->getLine() << ": factor : LPAREN expression RPAREN\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | CONST_INT {
        $nameLine = $CONST_INT->getText();
        $lineNo = $CONST_INT->getLine();
        $returnType = type::INT;

        ostringstream logStream;
        logStream << "Line " << $CONST_INT->getLine() << ": factor : CONST_INT\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | CONST_FLOAT {
        $nameLine = $CONST_FLOAT->getText();
        $lineNo = $CONST_FLOAT->getLine();
        $returnType = type::FLOAT;

        ostringstream logStream;
        logStream << "Line " << $CONST_FLOAT->getLine() << ": factor : CONST_FLOAT\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | v=variable INCOP {
        $nameLine = $v.nameLine + "++";
        $lineNo = $v.lineNo;

        ostringstream logStream;
        logStream << "Line " << $v.lineNo << ": factor : variable INCOP\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());

        if ($v.returnType == type::INT || $v.returnType == type::FLOAT) {
            $returnType = $v.returnType;
        } else {
            logError($v.lineNo, "Increment operator applied on non-numeric variable");
            $returnType = type::NOT_FOUND;
        }
    }
    | v=variable DECOP {
        $nameLine = $v.nameLine + "--";
        $lineNo = $v.lineNo;

        ostringstream logStream;
        logStream << "Line " << $v.lineNo << ": factor : variable DECOP\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());

        if ($v.returnType == type::INT || $v.returnType == type::FLOAT) {
            $returnType = $v.returnType;
        } else {
            logError($v.lineNo, "Decrement operator applied on non-numeric variable");
            $returnType = type::NOT_FOUND;
        }
    }
    ;
argument_list returns [string nameLine, int lineNo, vector<type> argType]
    : a=arguments {
        $nameLine = $a.nameLine;
        $lineNo = $a.lineNo;
        $argType = $a.argType;

        ostringstream logStream;
        logStream << "Line " << $a.lineNo << ": argument_list : arguments\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | {
        $nameLine = "";
        $lineNo = 0;
        $argType = vector<type>();

        ostringstream logStream;
        logStream << "Line 0: argument_list : \n\n\n";
        writeToParserLog(logStream.str());
    }
    ;
    
arguments returns [string nameLine, int lineNo, vector<type> argType]
    : a=arguments COMMA le=logic_expression {
        $nameLine = $a.nameLine + "," + $le.nameLine;
        $lineNo = $le.lineNo;
        $argType = $a.argType;
        $argType.push_back($le.returnType);

        ostringstream logStream;
        logStream << "Line " << $le.lineNo << ": arguments : arguments COMMA logic_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    | le=logic_expression {
        $nameLine = $le.nameLine;
        $lineNo = $le.lineNo;
        $argType = vector<type>();
        $argType.push_back($le.returnType);

        ostringstream logStream;
        logStream << "Line " << $le.lineNo << ": arguments : logic_expression\n\n" << $nameLine << "\n";
        writeToParserLog(logStream.str());
    }
    ;


    goto_statement returns [string nameLine, int lineNo]
        : GOTO ID SEMICOLON {
            $nameLine = "goto " + $ID->getText() + ";";
            $lineNo = $GOTO->getLine();
            ostringstream logStream;
            logStream << "Line " << $lineNo << ": goto_statement : GOTO ID SEMICOLON\n\n" << $nameLine << "\n";
            writeToParserLog(logStream.str());

            SymbolInfo* labelInfo = symbolTable.lookup($ID->getText());
            if (!labelInfo) {
                logError($lineNo, "no label declared named " + $ID->getText());
            }
        }
        ;
    label_statement returns [string nameLine, int lineNo]
        : ID COLON {
            $nameLine = $ID->getText() + ":";
            $lineNo = $ID->getLine();
            ostringstream logStream;
            logStream << "Line " << $lineNo << ": label_statement : ID COLON\n\n" << $nameLine << "\n";
            writeToParserLog(logStream.str());
        }
        ;



       
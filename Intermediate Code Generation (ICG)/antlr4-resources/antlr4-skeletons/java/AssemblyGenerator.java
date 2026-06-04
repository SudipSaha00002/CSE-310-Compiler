import org.antlr.v4.runtime.tree.ParseTree;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class AssemblyGenerator extends visitor<Void> {
    private final InstructionGenerator instructionGenerator;
    private final AssemblyOptimizer optimizer;
    private final AssemblyStruct struct;
    private final SymbolTable symbolTable;
    private final List<String> errors;

    public AssemblyGenerator() {
        this.symbolTable = new SymbolTable();
        this.instructionGenerator = new InstructionGenerator(symbolTable, this);
        this.optimizer = new AssemblyOptimizer();
        this.struct = new AssemblyStruct();
        this.errors = new ArrayList<>();
    }

    public List<String> getErrors() {
        return new ArrayList<>(errors);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public void writeAssembly(String filename, boolean optimize) throws IOException {
        if (hasErrors()) {
            System.err.println("Cannot generate assembly due to compilation errors:");
            for (String error : errors) {
                System.err.println(error);
            }
            return;
        }

        List<String> write_assmbly = instructionGenerator.getInstructions();
        struct.writeAssembly(filename, write_assmbly, optimize, symbolTable);
    }

    @Override
    public Void visitStart(C2105152Parser.StartContext content) {
        instructionGenerator.generateStartInstructions();
        visit(content.program());
        return null;
    }

    @Override
    public Void visitor_var_dec(C2105152Parser.var_dec content) {
        instructionGenerator.visitor_var_dec(content);
        return null;
    }

    @Override
    public Void visitor_func_def(C2105152Parser.func_def content) {
        instructionGenerator.visitor_func_def(content);
        return null;
    }

    @Override
    public Void visitor_com_stat(C2105152Parser.com_stat content) {
        instructionGenerator.visitor_com_stat(content);
        return null;
    }

    @Override
    public Void visitor_exp(C2105152Parser.exp content) {
        instructionGenerator.visitor_exp(content);
        return null;
    }

    @Override
    public Void visitor_logic_exp(C2105152Parser.logic_exp content) {
        instructionGenerator.visitor_logic_exp(content);
        return null;
    }

    @Override
    public Void visitor_rel_exp(C2105152Parser.rep_exp content) {
        instructionGenerator.visitor_rel_exp(content);
        return null;
    }

    @Override
    public Void visitor_simple_exp(C2105152Parser.simple_exp content) {
        instructionGenerator.visitor_simple_exp(content);
        return null;
    }

    @Override
    public Void visitor_term(C2105152Parser.term content) {
        instructionGenerator.visitor_term(content);
        return null;
    }

    @Override
    public Void visitor_unary_exp(C2105152Parser.unary_exp content) {
        instructionGenerator.visitor_unary_exp(content);
        return null;
    }

    @Override
    public Void visitor_factor(C2105152Parser.factor content) {
        instructionGenerator.visitor_factor(content);
        return null;
    }

    @Override
    public Void visitor_stat(C2105152Parser.stat content) {
        instructionGenerator.visitor_stat(content);
        return null;
    }

    void addError(String message, int line) {
        errors.add("Line " + line + ": " + message);
    }
}


import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static final String INPUT_FILE = "antlr4-resources/antlr4-skeletons/java/input/test.c";
    private static final String ASM_OUTPUT_FILE = "output/code.asm";
    private static final String OPT_ASM_OUTPUT_FILE = "output/optimized_code.asm";
    
    public static void main(String[] args) {
        try {
            validateInputFile();
            compileProgram(INPUT_FILE, ASM_OUTPUT_FILE, OPT_ASM_OUTPUT_FILE);
            System.out.println("Compilation completed successfully for: " + INPUT_FILE);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Compilation failed: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
    
    private static void validateInputFile() {
        Path inputPath = Paths.get(INPUT_FILE);
        if (!Files.exists(inputPath)) {
            throw new IllegalArgumentException("Input file does not exist: " + INPUT_FILE);
        }
        
        if (!INPUT_FILE.toLowerCase().endsWith(".c")) {
            System.out.println("Warning: Input file doesn't have .c extension: " + INPUT_FILE);
        }
    }
    
    private static void compileProgram(String inputFile, String asmFile, String optFile) 
            throws IOException {
        
       
        
       
        CharStream input = CharStreams.fromFileName(inputFile);
        C2105152Lexer lexer = new C2105152Lexer(input);
        
       
   
        
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        C2105152Parser parser = new C2105152Parser(tokens);
        

        
        ParseTree tree = parser.start();
        
        
        AssemblyGenerator generator = new AssemblyGenerator();
        generator.visit(tree);
        
        
        if (generator.hasErrors()) {
            System.err.println("Semantic errors found in " + inputFile + ":");
            for (String error : generator.getErrors()) {
                System.err.println(error);
            }
            throw new RuntimeException("Compilation failed due to semantic errors");
        }
        
      
        System.out.println("Writing unoptimized assembly to: " + asmFile);
        generator.writeAssembly(asmFile, false);
        
        System.out.println("Writing optimized assembly to: " + optFile);
        generator.writeAssembly(optFile, true);
    }
    
}
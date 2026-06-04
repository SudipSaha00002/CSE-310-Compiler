

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class AssemblyStruct {

    public void writeAssembly(String filename, List<String> write_assmbly, 
                            boolean optimize, SymbolTable symbolTable) throws IOException {
        List<String> output = optimize ? new AssemblyOptimizer().optimize(write_assmbly) : write_assmbly;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writeHeader(writer);
            writeDataSection(writer, symbolTable);
            writeCodeSection(writer, output);
            printLibrary(writer);
            writer.write("END START\n");
        }
    }

    private void writeHeader(BufferedWriter writer) throws IOException {
        writer.write(".MODEL SMALL\n");
        writer.write(".STACK 100h\n");
    }

    private void writeDataSection(BufferedWriter writer, SymbolTable symbolTable) throws IOException {
        writer.write(".DATA\n");
        List<SymbolInfo> globals = symbolTable.listSymbols();
        if (globals.isEmpty()) {
            writer.write("\tnumber DB 6 DUP (?)\n");
        } else {
            for (SymbolInfo global : globals) {
                if (global.isArr) {
                    writer.write("\t" + global.name + " DW " + global.arrayLength + " DUP (0)\n");
                } else {
                    writer.write("\t" + global.name + " DW 0\n");
                }
            }
            writer.write("\tnumber DB 6 DUP (?)\n");
        }
    }

    private void writeCodeSection(BufferedWriter writer, List<String> output) throws IOException {
        writer.write("\n.CODE\n");
        for (String instr : output) {
            writer.write(instr + "\n");
        }
    }

    private void printLibrary(BufferedWriter writer) throws IOException {
        writer.write("\nnew_line PROC\n");
        writer.write("\tPUSH AX\n\tPUSH DX\n");
        writer.write("\tMOV AH, 2\n\tMOV DL, 0Dh\n\tINT 21h\n");
        writer.write("\tMOV DL, 0Ah\n\tINT 21h\n");
        writer.write("\tPOP DX\n\tPOP AX\n\tRET\n");
        writer.write("new_line ENDP\n\n");
        
        writer.write("print_output PROC\n");
        writer.write("\tPUSH AX\n\tPUSH BX\n\tPUSH CX\n\tPUSH DX\n\tPUSH SI\n");
        writer.write("\tLEA SI, number\n\tMOV BX, 10\n\tADD SI, 4\n");
        writer.write("\tCMP AX, 0\n\tJGE positive\n\tJMP negate\n");
        writer.write("positive:\n\tXOR DX, DX\n\tDIV BX\n\tMOV [SI], DL\n");
        writer.write("\tADD [SI], '0'\n\tDEC SI\n\tCMP AX, 0\n\tJNE positive\n");
        writer.write("\tINC SI\n\tMOV byte ptr [SI + 5], '$'\n\tLEA DX, SI\n");
        writer.write("\tMOV AH, 9\n\tINT 21h\n");
        writer.write("\tPOP SI\n\tPOP DX\n\tPOP CX\n\tPOP BX\n\tPOP AX\n\tRET\n");
        writer.write("negate:\n\tPUSH AX\n\tMOV AH, 2\n\tMOV DL, '-'\n\tINT 21h\n");
        writer.write("\tPOP AX\n\tNEG AX\n\tJMP positive\n");
        writer.write("print_output ENDP\n\n");
        
        writer.write("println PROC\n");
        writer.write("\tCALL print_output\n\tCALL new_line\n\tRET\n");
        writer.write("println ENDP\n");
    }
}
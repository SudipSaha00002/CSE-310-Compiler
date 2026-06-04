

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class AssemblyOptimizer {

    public List<String> optimize(List<String> real) {
        List<String> phase1 = eliminateDeadCode(real);
        List<String> phase2 = optimizeRedundantInstructions(phase1);
        List<String> phase3 = optimizeLabels(phase2);
        return phase3;
    }

    private List<String> eliminateDeadCode(List<String> write_assmbly) {
        List<String> result = new ArrayList<>();
        Set<String> referencedLabels = findReferencedLabels(write_assmbly);
        
        for (String instr : write_assmbly) {
            String trimmed = instr.trim();
            if (trimmed.matches("L\\d+:")) {
                String labelName = trimmed.substring(0, trimmed.length() - 1);
                if (referencedLabels.contains(labelName)) {
                    result.add(instr);
                }
            } else {
                result.add(instr);
            }
        }
        return result;
    }

    private Set<String> findReferencedLabels(List<String> write_assmbly) {
        Set<String> referenced = new HashSet<>();
        Pattern labelRefPattern = Pattern.compile("\\b(J[A-Z]*|CALL|LOOP)\\s+(L\\d+)\\b");
        
        for (String instr : write_assmbly) {
            Matcher matcher = labelRefPattern.matcher(instr);
            while (matcher.find()) {
                referenced.add(matcher.group(2));
            }
        }
        return referenced;
    }

    private List<String> optimizeRedundantInstructions(List<String> write_assmbly) {
        List<String> result = new ArrayList<>();
        int n = write_assmbly.size();

        for (int i = 0; i < n; ) {
            String current = write_assmbly.get(i).trim();
            String next = (i + 1 < n) ? write_assmbly.get(i + 1).trim() : "";

            if (current.isEmpty() || isDirective(current)) {
                result.add(write_assmbly.get(i));
                i++;
                continue;
            }

            if (isRedundantMove(current, next)) {
                result.add(write_assmbly.get(i));
                i += 2;
                continue;
            }

            if (isRedundantPushPop(current, next)) {
                i += 2;
                continue;
            }

            if (isNoOpArithmetic(current)) {
                i++;
                continue;
            }

            if (isSelfMove(current)) {
                i++;
                continue;
            }

            result.add(write_assmbly.get(i));
            i++;
        }

        return result;
    }

    private boolean isDirective(String instruction) {
        return instruction.contains(" DW ") || instruction.contains(" DB ") ||
               instruction.endsWith(" PROC") || instruction.endsWith(" ENDP") ||
               instruction.contains(":");
    }

    private boolean isRedundantMove(String current, String next) {
        if (!current.startsWith("MOV") || !next.startsWith("MOV")) {
            return false;
        }

        String[] currentParts = parseMovInstruction(current);
        String[] nextParts = parseMovInstruction(next);

        if (currentParts == null || nextParts == null) {
            return false;
        }

        return currentParts[0].equals(nextParts[1]) && currentParts[1].equals(nextParts[0]);
    }

    private String[] parseMovInstruction(String instruction) {
        try {
            String[] parts = instruction.split(",", 2);
            if (parts.length != 2) return null;
            
            String dest = parts[0].replace("MOV", "").trim();
            String src = parts[1].split(";")[0].trim();
            return new String[]{dest, src};
        } catch (Exception e) {
            return null;
        }
    }

    private boolean isRedundantPushPop(String current, String next) {
        if (!current.startsWith("PUSH") || !next.startsWith("POP")) {
            return false;
        }

        String pushReg = current.split("\\s+", 2)[1].split(";")[0].trim();
        String popReg = next.split("\\s+", 2)[1].split(";")[0].trim();
        return pushReg.equalsIgnoreCase(popReg);
    }

    private boolean isNoOpArithmetic(String instruction) {
        return (instruction.startsWith("ADD") && instruction.contains(", 0")) ||
               (instruction.startsWith("SUB") && instruction.contains(", 0")) ||
               (instruction.startsWith("MUL") && instruction.contains(", 1")) ||
               (instruction.startsWith("OR") && instruction.matches(".*OR\\s+(\\w+),\\s*\\1.*"));
    }

    private boolean isSelfMove(String instruction) {
        if (!instruction.startsWith("MOV")) {
            return false;
        }

        String[] parts = parseMovInstruction(instruction);
        return parts != null && parts[0].equalsIgnoreCase(parts[1]);
    }

    private List<String> optimizeLabels(List<String> write_assmbly) {
        Map<String, String> labelMapping = new HashMap<>();
        List<String> result = new ArrayList<>();
        
        for (int i = 0; i < write_assmbly.size(); i++) {
            String current = write_assmbly.get(i).trim();
            if (current.matches("L\\d+:")) {
                List<String> consecutiveLabels = new ArrayList<>();
                consecutiveLabels.add(current.substring(0, current.length() - 1));
                
                int j = i + 1;
                while (j < write_assmbly.size() && write_assmbly.get(j).trim().matches("L\\d+:")) {
                    consecutiveLabels.add(write_assmbly.get(j).trim().substring(0, write_assmbly.get(j).trim().length() - 1));
                    j++;
                }
                
                if (consecutiveLabels.size() > 1) {
                    String targetLabel = consecutiveLabels.get(consecutiveLabels.size() - 1);
                    for (int k = 0; k < consecutiveLabels.size() - 1; k++) {
                        labelMapping.put(consecutiveLabels.get(k), targetLabel);
                    }
                    result.add(targetLabel + ":");
                    i = j - 1;
                } else {
                    result.add(write_assmbly.get(i));
                }
            } else {
                result.add(write_assmbly.get(i));
            }
        }
        
        for (int i = 0; i < result.size(); i++) {
            String instruction = result.get(i);
            for (Map.Entry<String, String> mapping : labelMapping.entrySet()) {
                instruction = instruction.replaceAll("\\b" + mapping.getKey() + "\\b", mapping.getValue());
            }
            result.set(i, instruction);
        }
        
        return result;
    }
}
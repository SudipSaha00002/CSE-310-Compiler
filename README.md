# CSE 310: Compiler Sessional Project

This repository contains the complete implementation of a C-like compiler developed for the **CSE 310: Compiler Sessional** course. The compiler is built incrementally across four main assignments/offlines.

**Author:** Student ID `2105152`  
**Language/Tools Used:** C++17, Flex, ANTLR4, Java 11, Maven  

---

## Table of Contents
1. [Project Structure](#project-structure)
2. [Phase 1: Symbol Table Implementation](#phase-1-symbol-table-implementation)
3. [Phase 2: Lexical Analysis](#phase-2-lexical-analysis)
4. [Phase 3: Syntax and Semantic Analysis](#phase-3-syntax-and-semantic-analysis)
5. [Phase 4: Intermediate Code Generation (ICG) & Optimization](#phase-4-intermediate-code-generation-icg--optimization)
6. [Example I/O](#example-io)
7. [Prerequisites & Installation](#prerequisites--installation)

---

## Project Structure

```text
CSE-310-Compiler/
├── Assignment_Specification/                     # Course PDF guidelines and specifications
├── Example_ios/                                  # Sample input and expected output files for each phase
│   ├── Assignment-1/
│   ├── Assignment-2/
│   ├── Assignment-3/
│   └── Assignment-4/
├── Implementation of Symbol Table/              # Phase 1: Symbol Table in C++
│   ├── 2105152_main.cpp                          # Main runner program
│   ├── 2105152_report_generator.cpp             # Generates hash function collision report
│   ├── 2105152_symbol_info.hpp                  # SymbolInfo header (defines tokens/types)
│   ├── 2105152_scope_table.hpp                  # ScopeTable header (nested hash tables)
│   ├── 2105152_symbol_table.hpp                 # SymbolTable header (scoped manager)
│   └── report.txt                                # Generated hash comparison report
├── Lexical Analysis/                             # Phase 2: Lexer using Flex
│   ├── 2105152.l                                # Lexical rules and token scanner definitions
│   ├── 2105152_symbol_info.hpp                  # Shared Symbol Table headers
│   ├── 2105152_scope_table.hpp
│   ├── 2105152_symbol_table.hpp
│   ├── 2105152_token.txt                        # Generated tokens output
│   └── 2105152_log.txt                          # Generated scanning logs
├── Syntax and Semantic Analysis/                 # Phase 3: Parser using ANTLR4
│   └── antlr4-resources/
│       ├── Expr.g4                               # Simple expressions grammar
│       ├── antlr-runtime-installation-script.sh  # Script to install ANTLR C++ runtime
│       ├── cmake-kitware-installation-script.sh  # Script to install modern CMake
│       └── antlr4-skeletons/
│           ├── cpp/                              # C++ ANTLR configuration
│           │   ├── C2105152Lexer.g4              # Lexer grammar rules
│           │   ├── C2105152Parser.g4             # C++ parser grammar & actions
│           │   ├── Ctester.cpp                   # C++ parser driver code
│           │   └── run-script.sh                 # Automation script for Phase 3 (C++)
│           └── java/                             # Java ANTLR configuration
│               ├── C8086Lexer.g4                 # Java-targeted lexer
│               ├── C8086Parser.g4                # Java-targeted parser
│               ├── Main.java                     # Java parser driver code
│               └── run-script.sh                 # Automation script for Phase 3 (Java)
└── Intermediate Code Generation (ICG)/           # Phase 4: AST-based 8086 ASM Generation
    ├── pom.xml                                   # Maven configuration
    ├── run-script.sh                             # Maven build and run script
    ├── mvnw                                      # Maven wrapper script
    └── antlr4-resources/
        └── antlr4-skeletons/
            ├── antlr4/
            │   ├── C2105152Lexer.g4              # Grammar rules
            │   └── C2105152Parser.g4
            └── java/                             # Compiler codebase (Java)
                ├── Main.java                     # Main compiler entrypoint
                ├── SymbolTable.java              # Java Symbol Table implementation
                ├── ScopeTable.java
                ├── SymbolInfo.java
                ├── HashFunc.java
                ├── HashOp.java
                ├── AssemblyStruct.java           # Internal structure for 8086 assembly instructions
                ├── AssemblyGenerator.java        # Visitor AST parser to output ASM
                ├── AssemblyOptimizer.java        # Peephole optimizer for ASM
                ├── InstructionGenerator.java
                ├── visitor.java                  # Custom parsing visitors
                └── twoPassvisitor.java
```

---

## Phase 1: Symbol Table Implementation

A scoped Symbol Table implementation in C++ using a series of custom chained hash tables. Each time a scope block starts `{` or ends `}`, a new `ScopeTable` is created and chained to its parent, mimicking C-scope rules.

### Key Components:
- **`SymbolInfo`**: Represents an identifier/token, storing its name and type.
- **`ScopeTable`**: Individual hash table containing a bucket array of `SymbolInfo` nodes. It handles local inserts, lookups, and deletions.
- **`SymbolTable`**: The global manager that keeps track of the current scope, inserts new nested scopes, resolves lookups by searching upwards from the current scope to the global scope, and deletes nested scopes.

### Hash Functions Compared:
- **SDBM Hash** (Default)
- **DJB2 Hash**
- **PR Hash**
- **FNV-1a Hash**
- **Jenkins One-at-a-time Hash**

### Compilation & Execution:
1. **Build the main Symbol Table tester**:
   ```bash
   g++ -std=c++17 "Implementation of Symbol Table/2105152_main.cpp" -o main_symbol_table
   ./main_symbol_table [SDBMHash|PrHash|FNV1aHash|JenkinsHash|DJB2Hash]
   ```
   *Note: Runs on `sample_input.txt` by default and outputs to `output.txt`.*

2. **Generate the collision report**:
   ```bash
   g++ -std=c++17 "Implementation of Symbol Table/2105152_report_generator.cpp" -o report_generator
   ./report_generator
   ```
   *Note: Generates `report.txt` which compares collision rates among all 5 hashing functions.*

---

## Phase 2: Lexical Analysis

A lexical analyzer built using **Flex (Fast Lexical Analyzer)** that processes C-like source code.

### Key Features:
- Flex states (`CHAR_STATE`, `STRING_STATE`, `SINGLE_COMMENT`, `MULTI_COMMENT`) are used to parse complex tokens such as multiline strings, nested comments, and character constants.
- Integrates the Phase 1 Symbol Table to store and print identifiers (`ID`) and constants.
- Outputs token patterns to `2105152_token.txt` and comprehensive logs (including line counts, token types, and syntax/lexical errors) to `2105152_log.txt`.

### Compilation & Execution:
```bash
cd "Lexical Analysis"
flex 2105152.l
g++ lex.yy.c -o lexer
./lexer <input_file.txt>
```

---

## Phase 3: Syntax and Semantic Analysis

Parses structural blocks of a C-like grammar using **ANTLR4** parser generator. This phase has support for both C++ and Java output runtimes.

### C++ Setup:
Uses grammar rules defined in `C2105152Lexer.g4` and `C2105152Parser.g4` to generate parser source files, then compiles them alongside `Ctester.cpp` using the native C++ ANTLR runtime.
- **Run script**: [run-script.sh](file:///home/sudip-kumar-saha/Desktop/CSE-310-Compiler/Syntax%20and%20Semantic%20Analysis/antlr4-resources/antlr4-skeletons/cpp/run-script.sh)
- **Compile and Run (C++)**:
  ```bash
  cd "Syntax and Semantic Analysis/antlr4-resources/antlr4-skeletons/cpp"
  ./run-script.sh <input_file.c>
  ```
  This creates compiled binaries and writes parsing outputs to `./output/log.txt` and `./output/error.txt`.

### Java Setup:
Uses `C8086Lexer.g4` and `C8086Parser.g4` to generate Java source parser files.
- **Compile and Run (Java)**:
  ```bash
  cd "Syntax and Semantic Analysis/antlr4-resources/antlr4-skeletons/java"
  ./run-script.sh <input_file.c>
  ```

---

## Phase 4: Intermediate Code Generation (ICG) & Optimization

An AST-visitor-based assembly generator that translates C-like syntax into optimized **8086 Assembly Language** instructions.

### Compiler Pipeline:
1. **Parsing**: ANTLR4 parses the C-like input source file (`test.c`).
2. **Semantic Verification**: Check for variables declared twice, type mismatches, variable scope validation, and illegal functions inside `AssemblyGenerator.java`.
3. **Assembly Generation**: Generates 8086-compatible assembly structures.
4. **Peephole Optimization**: `AssemblyOptimizer.java` intercepts redundant operations (e.g., redundant store/load sequences like `MOV AX, BX` followed by `MOV BX, AX`, or useless additions of `0`) and trims the output assembly file.

### Compilation & Execution:
Built as a Maven Java project:
```bash
cd "Intermediate Code Generation (ICG)"
./run-script.sh
```
This executes the Maven wrapper script which compiles the project and compiles the input C file located at `antlr4-resources/antlr4-skeletons/java/input/test.c`.

Generated assembly files are outputted to:
- **Unoptimized**: `output/code.asm`
- **Peephole Optimized**: `output/optimized_code.asm`

---

## Example I/O

Sample inputs and output references for all four compiler assignments are organized in the `Example_ios` directory:
- [Assignment-1 Sample Input](file:///home/sudip-kumar-saha/Desktop/CSE-310-Compiler/Example_ios/Assignment-1/sample_input.txt) & [Sample Output](file:///home/sudip-kumar-saha/Desktop/CSE-310-Compiler/Example_ios/Assignment-1/sample_output.txt)
- Check other folders under `Example_ios` for references.

---

## Prerequisites & Installation

### Core Dependencies:
- **C++ Compiler**: GCC (supporting C++17 or higher)
- **Flex**: `sudo apt install flex`
- **Java Development Kit**: JDK 11 or higher
- **ANTLR4 Tool & Runtime**:
  - Install ANTLR command-line tool `antlr4` (recommended version `4.13.2`).
  - For Phase 3 C++, build the C++ runtime inside `antlr4-resources`:
    ```bash
    cd "Syntax and Semantic Analysis/antlr4-resources"
    chmod +x antlr-runtime-installation-script.sh cmake-kitware-installation-script.sh
    ./cmake-kitware-installation-script.sh
    ./antlr-runtime-installation-script.sh
    ```

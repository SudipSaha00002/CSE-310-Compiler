#include <iostream>
#include <fstream>
#include <set>
#include "antlr4-runtime.h"
#include "C2105152Lexer.h"
#include "C2105152Parser.h"
#include "2105152_symbol_table.hpp"

using namespace std;
using namespace antlr4;


ofstream ParserLog("output/log.txt");
ofstream errorFile("output/error.txt");
ofstream lexLogFile("output/lexerLog.txt");
int error_count = 0;
set<string> reported_errors;

unsigned int sdbmHash(const char *p) {
    unsigned int hash = 0;
    auto *str = (unsigned char *) p;
    int c{};
    while ((c = *str++)) {
        hash = c + (hash << 6) + (hash << 16) - hash;
    }
    cerr << "Hash for " << p << ": " << hash << " % " << 7 << " = " << (hash % 7) << "\n";
    return hash;
}

SymbolTable symbolTable(7, sdbmHash);

// void logError(int line, const string& message) {
//     string error_key = to_string(line) + ":" + message;
//     if (reported_errors.find(error_key) == reported_errors.end()) {
//         errorFile << "Error at line " << line << ": " << message << "\n";
//         error_count++;
//         reported_errors.insert(error_key);
//     }
// }
void logError(int line, const string& message) {
    string error_key = to_string(line) + ":" + message;
    if (reported_errors.find(error_key) == reported_errors.end()) {
        string error_message = "Error at line " + to_string(line) + ": " + message;
        errorFile << error_message << "\n";
        errorFile.flush();
        if (!ParserLog.is_open()) {
            ParserLog.open("output/log.txt", std::ios::app);
            if (!ParserLog) {
                std::cerr << "Error opening ParserLog.txt" << std::endl;
            }
        }
        ParserLog << error_message << "\n";
        ParserLog.flush();
        error_count++;
        reported_errors.insert(error_key);
    }
}


int main(int argc, const char* argv[]) {
    if (argc < 2) {
        cerr << "Usage: " << argv[0] << " <input_file>" << endl;
        return 1;
    }

    ifstream inputFile(argv[1]);
    if (!inputFile.is_open()) {
        cerr << "Error opening input file: " << argv[1] << endl;
        return 1;
    }

    ANTLRInputStream input(inputFile);
    C2105152Lexer lexer(&input);
    CommonTokenStream tokens(&lexer);
    C2105152Parser parser(&tokens);

    parser.removeErrorListeners();
    parser.start();

    inputFile.close();
    ParserLog.close();
    errorFile.close();
    lexLogFile.close();

    return 0;
}

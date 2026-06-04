#include <iostream>
#include <string>
#include <sstream>
#include "2105152_symbol_info.hpp"
#include "2105152_symbol_table.hpp"
#include "2105152_scope_table.hpp"


using namespace std;

typedef unsigned int (*HashFunction)(const string&);

int main(int argc, char* argv[]) {
    HashFunction hashFunc;
    if(argc < 2){
        hashFunc = ScopeTable::SDBMHash;
    }else{
        if (argv[1] == string("SDBMHash")){
            hashFunc = ScopeTable::SDBMHash;
        }else if(argv[1] == string("PrHash")){
            hashFunc = ScopeTable::PRHash;
        }else if(argv[1] == string("FNV1aHash")){
            hashFunc = ScopeTable::FNV1aHash;
        }else if(argv[1] == string("JenkinsHash")){
            hashFunc = ScopeTable::JenkinsHash;
        }else if(argv[1] == string("DJB2Hash")){
            hashFunc = ScopeTable::hash_djb2;
        }else{
            hashFunc = ScopeTable::SDBMHash;
            cout<<"Hash function not recognized"<<endl;
        }
    }

    freopen("sample_input.txt", "r", stdin);
    // freopen("input2.txt", "r", stdin);
    // freopen("input3.txt", "r", stdin);
     freopen("output.txt", "w", stdout);
    SymbolTable table(hashFunc);
    string cmdLine;
    int cmdNo = 1;
    while (getline(cin, cmdLine)) {
        if (cmdLine.empty()) continue;
        stringstream ss(cmdLine);
        string cmd;
        ss >> cmd;
        if (cmd == "I") {
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            table.insert(ss);
        } else if (cmd == "L") {
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            table.lookup(ss);
        } else if (cmd == "D") {
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            table.remove(ss);
        } else if (cmd == "S") {
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            table.enterScope();
        } else if (cmd == "E") {
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            table.exitScope();
        } else if (cmd == "P") {
            string which;
            ss >> which;
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            if (which == "C") table.printCurrent();
            else if (which == "A") table.printAll();
        } else if (cmd == "Q") {
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;
            break;
        }
    }
 

    return 0;
}

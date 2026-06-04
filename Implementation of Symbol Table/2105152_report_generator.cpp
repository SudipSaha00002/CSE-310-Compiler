#include <iostream>
#include <fstream>
#include <string>
#include <sstream>
#include "2105152_symbol_info.hpp"
#include "2105152_symbol_table.hpp"
#include "2105152_scope_table.hpp"
#define TABLE_SIZE 7

using namespace std;


unsigned int hash_sdbm(const string& str) { return ScopeTable::SDBMHash(str); }
unsigned int hash_djb2(const string& str) { return ScopeTable::hash_djb2(str); }
unsigned int hash_pr(const string& str) { return ScopeTable::PRHash(str); }
unsigned int hash_fnv1a(const string& str) { return ScopeTable::FNV1aHash(str); }
unsigned int jenkins_hash(const string& str) { return ScopeTable::JenkinsHash(str); }


typedef unsigned int (*HashFunction)(const string&);

int main() {
    
    HashFunction functions[] = { hash_sdbm, hash_djb2, hash_pr, hash_fnv1a, jenkins_hash };
    const char* names[] = { "SDBM", "DJB2", "PR", "FNV1a", "Jenkins" };

    freopen("sample_input.txt", "r", stdin);
    // freopen("input2.txt", "r", stdin);
    // freopen("input3.txt", "r", stdin);
    freopen("output.txt", "w", stdout);

    ofstream report("report.txt");

    for (int i = 0; i < 5; i++) {
        cout << "Hash Function: " << names[i] << endl;

        SymbolTable table(functions[i]);
        string cmdLine;
        int cmdNo = 1;

        while (getline(cin, cmdLine)) {
            if (cmdLine.empty()) continue;
            stringstream ss(cmdLine);
            string cmd;
            ss >> cmd;
            cout << "Cmd " << cmdNo++ << ": " << cmdLine << endl;

            if (cmd == "I") {
                table.insert(ss);
            } else if (cmd == "L") {
                table.lookup(ss);
            } else if (cmd == "D") {
                table.remove(ss);
            } else if (cmd == "S") {
                table.enterScope();
            } else if (cmd == "E") {
                table.exitScope();
            } else if (cmd == "P") {
                string which;
                ss >> which;
                if (which == "C") table.printCurrent();
                else if (which == "A") table.printAll();
            } else if (cmd == "Q") {
                break;
            }
        }

        // report<< table.gettotalCollision() << endl;
        double collision_ratio = (((double)table.printTotalCollisions()/table.getNum_scope_tables())/TABLE_SIZE) *100; 

        report << "Hash Function: " << names[i] << endl;
        report << "Total Collisions: " << table.printTotalCollisions() << endl;
        report << "Total Scope Tables: " << table.getNum_scope_tables() << endl;
        report << "Collision Ratio: " << collision_ratio << endl;
        report << "----------------------------------------" << endl;

        cin.clear();
        cin.seekg(0); 
    }

    report.close();
    return 0;
}

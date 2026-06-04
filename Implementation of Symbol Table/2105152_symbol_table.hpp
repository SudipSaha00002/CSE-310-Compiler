#pragma once
#include <iostream>
#include <string>
#include <sstream>
using namespace std;
#include "2105152_symbol_info.hpp"
#include "2105152_scope_table.hpp"


typedef unsigned int (*HashFunction)(const string&);
class SymbolTable {// Updated to use HashFunction type
    ScopeTable* curr;  //here we point to the top of the scope table
    int num_bucket= 1;
    int totalCollision ;
    int num_scope_table = 1;
    HashFunction hashFunc;
public:
    SymbolTable(HashFunction hashFunc);
    ~SymbolTable();
    void enterScope();
    void exitScope();
    void insert(stringstream& ss);
    void remove(stringstream& ss);
    void lookup(stringstream& ss);
    void printCurrent();
    void printAll();
    void printIndent(ScopeTable* scope, const string& indent = "");
    unsigned int gettotalCollision();
    unsigned int getNum_scope_tables();
    void findName(const string& name);
    string functionType(stringstream& ss);
    string dataType(stringstream& ss);
    unsigned int  printTotalCollisions();
    
};

SymbolTable::SymbolTable(HashFunction hashFunc) {
    this->num_bucket = num_bucket;
    this->totalCollision = 0;
    this->num_scope_table = 1;
    curr = new ScopeTable(num_bucket, NULL, hashFunc);
    this->hashFunc = hashFunc;
    cout << "\tScopeTable# 1 created\n";
}


SymbolTable::~SymbolTable() {

    
    while (curr) {
        exitScope();
    }
}


unsigned int SymbolTable :: gettotalCollision(){
    return this-> totalCollision;
}

unsigned int SymbolTable :: getNum_scope_tables(){
    return this->num_scope_table;
}
//here we create a new scope table and assign it to the curr
//and also we increment the number of scope table
//then we update the bucket counter after assignment 
void SymbolTable::enterScope() {
    ScopeTable* newS = new ScopeTable(num_bucket + 1, curr, this->hashFunc);
    curr = newS;
    num_bucket++;
    num_scope_table++;
    cout << "\tScopeTable# " << curr->getId() << " created" << endl;
}


void SymbolTable::exitScope() {
    if (curr == NULL) {
        cout << "\tNo curr scope to exit" << endl;
        return;
    }
    this->totalCollision+= curr->getCollision();
    // we store scope information before removing and
    //after removing we update the current pointer to the parent
    int id = curr->getId();
    ScopeTable* parentS = curr->getParent();

    delete curr;
    curr = parentS;
    cout << "\tScopeTable# " << id << " removed" << endl;
}

// we use this function is used to check if the name is already present in the table
void SymbolTable::findName(const string& name) {
    cout << "\t'" << name << "' already exists in the current ScopeTable" << endl;
}

// we use this function to parse the function composite type
string SymbolTable::functionType(stringstream& ss) {

    string returnType;
    string parameter;
    string composite;
    ss >> returnType;
    composite = returnType + "<==(";
    bool first = true;
    while (ss >> parameter) {
        if (!first) composite += ",";
        composite += parameter;
        first = false;
    }
    composite += ")";
    return composite;
}

// we use this function to parse the composite data type
// it is used to parse the struct and union
// it will take the base type and field name and return the composite type
string SymbolTable::dataType(stringstream& ss) {
    string base;
    string fieldName;
    string composite = "{";
    bool first = true;
    while (ss >> base >> fieldName) {
        if (!first) composite += ",";
        composite+= "(" + base + "," + fieldName + ")";
        first = false;
    }
    composite += "}";
    return composite;
}
//here we report for the duplicate name
//
void SymbolTable::insert(stringstream& ss) {
    string name, type;
    ss >> name >> type;
    //
    bool s = false;
    if (type == "FUNCTION") {
        string compositeType = functionType(ss);
        s = curr->insert(name, type, compositeType);
    } 

    else if (type == "STRUCT" || type == "UNION") {
        string compositeType = dataType(ss);
        s = curr->insert(name, type, compositeType);
    } 
    else {
        s = curr->insert(name, type);
    }
    if (!s) {
        findName(name);
    }
}



void SymbolTable::remove(stringstream& ss) {
    string name;
    if (!(ss >> name)) {
        cout << "\tNumber of parameters mismatch for the command D" << endl;
        return;
    }
    if (!curr->deleteSymbol(name))
        cout << "\tNot found in the current ScopeTable" << endl;
}


void SymbolTable::lookup(stringstream& ss) {
    string name;
    ss >> name;
    
    // here we check for the  parameter errors
    // if the name is empty or there are extra parameters
    // we will report the error
    if (name.empty() || (ss >> ws && !ss.eof())) {
        cout << "\tNumber of parameters mismatch for the command L" << endl;
        return;
    }
    
    // we search through scope hierarchy . we search from current scope upword
    // we  start from the current scope and go to the parent
    // we check if the name is present in the current scope
    for (ScopeTable* scope = curr; scope != NULL; scope = scope->getParent()) {
        //we lookup in curr scope
        int bucket_no = -1;
        int pos = -1;
        SymbolInfo* result = scope->lookup(name, bucket_no, pos);
        if (result != NULL) {
            cout << "\t'" << name << "' found in ScopeTable# " << scope->getId() << " at position " << bucket_no + 1 << ", " << pos << endl;
            return;
        }
    }
    cout << "\t'" << name << "' not found in any of the ScopeTables" << endl;
}

//we  print the current scope table
void SymbolTable::printCurrent() {
    curr->print();
}


void SymbolTable::printAll() {
    printIndent(curr, "");
}


void SymbolTable :: printIndent(ScopeTable* scope, const string& indent) {
    if (!scope) return;
    scope->print(indent);
    printIndent(scope->getParent(), indent + "\t");
}
unsigned int SymbolTable::printTotalCollisions() {
    int total = totalCollision;
    if (curr) {
        total += curr->getCollision(); 
    }
    return total;
    // cout << "\tTotal collisions for this hash function: " << total << endl;
}


// #pragma once
// #include <iostream>
// #include <string>
// #include <sstream>
// #include <fstream>
// #include <map>
// using namespace std;
// #include "2105152_symbol_info.hpp"
// #include "2105152_scope_table.hpp"

// class SymbolTable {
// private:
//     ScopeTable* current_scope;
//     // int id_count;
//     int bucket_size;
//     // unsigned int (*hash_func)(string);
//     unsigned int (*hash_func)(const char*);
//     map<string, int> child_count_map;

// public:
//     // SymbolTable(int bucketSize,unsigned int (*hash_function)(string)) {
//     SymbolTable(int bucketSize, unsigned int (*hash_function)(const char*)) {
//         this->bucket_size = bucketSize;
//         this->hash_func = hash_function;
//         // this->id_count = 1;
//         // current_scope = new ScopeTable(id_count, bucketSize, nullptr, hash_function);
//         current_scope = new ScopeTable("1", bucket_size, nullptr, hash_function);
//         child_count_map["1"] = 0;
//     }

//     ~SymbolTable() {
//         while (current_scope != nullptr) {
//             ScopeTable* parent = current_scope->getParent();
//             delete current_scope;
//             current_scope = parent;
//         }
//     }

//     // void enter_scope() {
//     //     id_count++;
//     //     ScopeTable* new_scope = new ScopeTable(id_count, bucket_size, current_scope, hash_func);
//     //     current_scope = new_scope;
//     // }

//     void enter_scope() {
//         string parent_id = current_scope->getId();
//         child_count_map[parent_id] += 1;
//         string new_id = parent_id + "." + to_string(child_count_map[parent_id]);
//         ScopeTable* new_scope = new ScopeTable(new_id, bucket_size, current_scope, hash_func);
//         current_scope = new_scope;
//         child_count_map[new_id] = 0;
//     }

//     void exit_scope() {
//         if (current_scope == nullptr) return;
        
//         ScopeTable* parent = current_scope->getParent();
//         delete current_scope;
//         current_scope = parent;
//     }

//     bool insert_symbol(SymbolInfo symbol, ofstream& logout) {
//         if (current_scope == nullptr) return false;
//         return current_scope->insert(symbol.getName(), symbol.getType(),logout);
//     }

//     bool remove_symbol(string name) {
//         if (current_scope == nullptr) return false;
//         return current_scope->remove(name);
//     }

//     SymbolInfo* lookup_symbol(string name) {
//         ScopeTable* scope = current_scope;
//         while (scope != nullptr) {
//             SymbolInfo* symbol = scope->lookup(name);
//             if (symbol != nullptr) return symbol;
//             scope = scope->getParent();
//         }
//         return nullptr;
//     }

//     void print_current_scope(ofstream& logout) {
//         if (current_scope != nullptr) {
//             current_scope->print(logout);
//         }
//     }

//     void print_all_scope(ofstream& logout) {
//         ScopeTable* scope = current_scope;
//         while (scope != nullptr) {
//             scope->print(logout);
//             scope = scope->getParent();
//         }
//     }
//     ScopeTable* getCurrentScope() {
//         return current_scope;
//     }
// };


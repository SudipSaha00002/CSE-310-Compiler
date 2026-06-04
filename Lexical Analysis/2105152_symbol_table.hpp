#pragma once
#include <iostream>
#include <string>
#include <sstream>
#include <fstream>
#include "2105152_symbol_info.hpp"
#include "2105152_scope_table.hpp"
using namespace std;

typedef unsigned int (*HashFunction)(const char*);

class SymbolTable {
private:
    ScopeTable* curr_scope;  //here we point to the top of the scope table
    int bucket_size;
    HashFunction hash_func;  
    int num_bucket= 1;
    int totalCollision ;
    int num_scope_table = 1;
    // Store child counts directly in SymbolTable
    // Map each scope ID to its next available child count
    int* child_counts;
    int max_scopes;
    int curr_scope_index;
    string* scope_ids;

public:
    SymbolTable(int bucketSize, HashFunction hash_func);
    ~SymbolTable();
    int findScopeIndex(const string& scope_id);
    void enter_scope();
    void exit_scope();
    bool insert(SymbolInfo symbol, ofstream& logout);
    bool remove(string name);
    SymbolInfo* lookup(string name);
    void printCurrent(ofstream& logout);
    void printAll(ofstream& logout);
    void printIndent(ScopeTable* scope, const string& indent = "");
    unsigned int gettotalCollision();
    unsigned int getNum_scope_tables();
    void findName(const string& name);
    string functionType(stringstream& ss);
    string dataType(stringstream& ss);
    unsigned int  printTotalCollisions();
    ScopeTable* getCurrentScope();
};


SymbolTable::SymbolTable(int bucketSize, HashFunction hash_func) {
    this->bucket_size = bucketSize;
    this->hash_func = hash_func;
    max_scopes = 100;
    child_counts = new int[max_scopes];
    scope_ids = new string[max_scopes];
    curr_scope_index = 0;
    totalCollision = 0;
    scope_ids[0] = "1";  // setting up the first scope
    child_counts[0] = 0;
    curr_scope = new ScopeTable("1", bucket_size, NULL, hash_func);
    num_scope_table = 1;
}

SymbolTable::~SymbolTable() {
    while (curr_scope != NULL) {
        ScopeTable* parent = curr_scope->getParent();
        delete curr_scope;
        curr_scope = parent;
    }
    
    // Clean up arrays
    delete[] child_counts;
    delete[] scope_ids;
}

unsigned int SymbolTable::gettotalCollision() {
    return totalCollision;
}
unsigned int SymbolTable::getNum_scope_tables() {
    return num_scope_table;
}
unsigned int SymbolTable::printTotalCollisions() {
    return totalCollision;
}


int SymbolTable::findScopeIndex(const string& scope_id) {
    for (int i = 0; i <= curr_scope_index; i++) {
        if (scope_ids[i] == scope_id) {
            return i;
        }
    }
    return -1;
}

//here we create a new scope table and assign it to the curr
//and also we increment the number of scope table
//then we update the bucket counter after assignment 
void SymbolTable::enter_scope() {
    string parent_id = curr_scope->getId();
    int parent_index = findScopeIndex(parent_id);
    
    if (parent_index != -1) {
        child_counts[parent_index]++; // we increment the child count for this parent
        string new_id = parent_id + "." + to_string(child_counts[parent_index]); // creating the new ID for the child scope
        curr_scope_index++;
        if (curr_scope_index >= max_scopes) {
            int new_max = max_scopes * 2;
            int* new_counts = new int[new_max];
            string* new_ids = new string[new_max];
            
            for (int i = 0; i < max_scopes; i++) {
                new_counts[i] = child_counts[i];
                new_ids[i] = scope_ids[i];
            }
            
            delete[] child_counts;
            delete[] scope_ids;
            
            child_counts = new_counts;
            scope_ids = new_ids;
            max_scopes = new_max;
        }
        
        scope_ids[curr_scope_index] = new_id;
        child_counts[curr_scope_index] = 0;
        
        ScopeTable* new_scope = new ScopeTable(new_id, bucket_size, curr_scope, hash_func);
        curr_scope = new_scope;
    }
}

void SymbolTable::exit_scope() {
    if (curr_scope == NULL) 
    return;
    
    
    string current_id = curr_scope->getId();
    int index = findScopeIndex(current_id);
    if (index != -1 && index == curr_scope_index) {
        curr_scope_index--;
    }
    //after removing we update the current pointer to the parent
    ScopeTable* parent = curr_scope->getParent();
    delete curr_scope;
    curr_scope = parent;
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


bool SymbolTable::insert(SymbolInfo symbol, ofstream& logout) {
    if (curr_scope == NULL) 
        return false;
    return curr_scope->insert(symbol.getName(), symbol.getType(), logout);
}

bool SymbolTable::remove(string name) {
    if (curr_scope == NULL) 
        return false;
    return curr_scope->deleteSymbol(name);
}

SymbolInfo* SymbolTable::lookup(string name) {
    ScopeTable* scope = curr_scope;
    while (scope != NULL) {
        SymbolInfo* symbol = scope->lookup(name);
        if (symbol != NULL) return symbol;
        scope = scope->getParent();
    }
    return NULL;
}


void SymbolTable::printCurrent(ofstream& logout) {
    if (curr_scope != NULL) {
        curr_scope->print(logout);
    }
}

void SymbolTable::printAll(ofstream& logout) {
    ScopeTable* scope = curr_scope;
    while (scope != NULL) {
        scope->print(logout);
        scope = scope->getParent();
    }
}

ScopeTable* SymbolTable::getCurrentScope() {
    return curr_scope;
}

// void SymbolTable :: printIndent(ScopeTable* scope, const string& indent) {
//     if (!scope) return;
//     scope->print(indent);
//     printIndent(scope->getParent(), indent + "\t");
// }
// unsigned int SymbolTable::printTotalCollisions() {
//     int total = totalCollision;
//     if (curr) {
//         total += curr->getCollision(); 
//     }
//     return total;
    // cout << "\tTotal collisions for this hash function: " << total << endl;
// }
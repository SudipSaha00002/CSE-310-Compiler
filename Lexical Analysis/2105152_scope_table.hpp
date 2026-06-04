#pragma once
#include <iostream>
#include <string>
#include <fstream>
#include "2105152_symbol_info.hpp"
using namespace std;

typedef unsigned int (*HashFunction)(const char*);

class ScopeTable {
private:
    string id;
    int bucket_size;
    SymbolInfo** table;
    ScopeTable* parent;
    ScopeTable* child;
    unsigned int collision=0;
    HashFunction hash_func;

public:
    ScopeTable(string id, int bucket_size, ScopeTable* parent, HashFunction hash_function);
    ~ScopeTable();
    string getId() const;
    ScopeTable* getParent() const;
    ScopeTable* getChild() const;
    void setChild(ScopeTable* child);
    void setParent(ScopeTable* parent);
    void setCollision(unsigned int  collision);
    unsigned int getCollision();
    bool insert(string name, string type, ofstream& logout);
    SymbolInfo* lookup(string name);
    bool deleteSymbol(string name);
    void print(ofstream& logout);
};

ScopeTable::ScopeTable(string id, int bucket_size, ScopeTable* parent, HashFunction hash_function) {
    this->id = id;
    this->bucket_size = bucket_size;
    this->parent = parent;
    this->hash_func = hash_function;
    this->child = NULL;
    this ->collision = 0;
    table = new SymbolInfo*[bucket_size];
    for (int i = 0; i < bucket_size; i++) {
        table[i] = NULL;
    }
}

ScopeTable::~ScopeTable() {
    for (int i = 0; i < bucket_size; i++) {
        SymbolInfo* curr = table[i];
        while (curr != NULL) {
            SymbolInfo* temp = curr;
            curr = curr->getNext();
            delete temp;
        }
    }
    delete[] table;
}

string ScopeTable::getId() const {
    return id;
}

ScopeTable* ScopeTable::getParent() const {
    return parent;
}
ScopeTable* ScopeTable::getChild() const {
    return child;
}
void ScopeTable::setChild(ScopeTable* child) {
    this->child = child;
}
void ScopeTable::setParent(ScopeTable* parent) {
    this->parent = parent;
}
void ScopeTable::setCollision(unsigned int collision) {
    this->collision = collision;
}
unsigned int ScopeTable::getCollision() {
    return collision;
}

bool ScopeTable::insert(string name, string type, ofstream& logout) {
    SymbolInfo* existing = lookup(name);
    if (existing != NULL) {
        int bucket_no = hash_func(name.c_str()) % bucket_size;
        
        //for finding the position of the existing symbol in the bucket
        int position = 0;
        SymbolInfo* curr = table[bucket_no];
        while (curr != NULL && curr->getName() != name) {
            curr = curr->getNext();
            position++;
        }
        
        logout << "< " << name << " : " << type << " > already exists in ScopeTable# " << id << " at position " << bucket_no << ", " << position << "\n";
        return false;
    }

    int bucket_no = hash_func(name.c_str()) % bucket_size;
    SymbolInfo* newSymbol = new SymbolInfo(name, type);
    
    // it is used to if there is any bucket empty or not 
    // if the bucket is empty, insert the new symbol directly
    if (table[bucket_no] == NULL) {
        table[bucket_no] = newSymbol;
        return true;
    }
    
    SymbolInfo* curr = table[bucket_no];
    int pos = 0;
    //if the bucket is not empty we check the linked list and terverse it   
    //it is used to check if the name is already present in the table or not
    while (curr->getNext() != NULL) {
        curr = curr->getNext();
        pos++;
    }
    curr->setNext(newSymbol);
    return true;
}

SymbolInfo* ScopeTable::lookup(string name) {
    int bucket_no = hash_func(name.c_str()) % bucket_size;
    SymbolInfo* curr = table[bucket_no];
    while (curr != NULL) {
        if (curr->getName() == name)
            return curr;
        curr = curr->getNext();
    }
    return NULL;
}

bool ScopeTable::deleteSymbol(string name) {
    int bucket_no = hash_func(name.c_str()) % bucket_size;
  
    SymbolInfo* curr = table[bucket_no];
    SymbolInfo* prev = NULL;
    
    while (curr != NULL) {
        if (curr->getName() == name) {
            if (prev == NULL) {
                table[bucket_no] = curr->getNext();
            } else {
                prev->setNext(curr->getNext());
            }
            delete curr;
            return true;
        }
        prev = curr;
        curr = curr->getNext();
    }
    
    return false;
}

void ScopeTable::print(ofstream& logout) {
    logout << "ScopeTable # " << id << "\n";
    for (int i = 0; i < bucket_size; i++) {
        if (table[i] != NULL) {
            logout << i << " --> ";
            SymbolInfo* curr = table[i];
            while (curr != NULL) {
                logout << "< " << curr->getName() << " : " << curr->getType() << " >";
                curr = curr->getNext();
            }
            logout << "\n";
        }
    }
    logout << "\n";
}
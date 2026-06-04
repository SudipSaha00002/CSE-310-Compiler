#pragma once
#include <iostream>
#include <string>
#include <sstream>
using namespace std;
#include "2105152_symbol_info.hpp"
#include <random>
#include <chrono>
#define TABLE_SIZE 7

typedef unsigned int (*HashFunction)(const string&);

class ScopeTable{
    SymbolInfo** table;
    int id;
    ScopeTable* parent;
    ScopeTable* child;
    unsigned int collision=0;
    HashFunction hashFunc;
    
public:
    ScopeTable(int id, ScopeTable* parent = NULL,HashFunction hashFunc=NULL);
    ~ScopeTable();
    int getId() const;
    ScopeTable* getParent() const;
    ScopeTable* getChild() const;
    void setChild(ScopeTable* child);
    void setParent(ScopeTable* parent);
    void setCollision(unsigned int  collision);
    unsigned int getCollision();

    void setId(int id);
    bool insert(string name, string type, string composite = "");
    SymbolInfo* lookup(string name, int& bucket_no, int& pos);
    bool deleteSymbol(string name);
    void print(const string& indent) const;
    static unsigned int SDBMHash(const string& str);
    static unsigned int hash_djb2(const string& str);
    static unsigned int FNV1aHash(const string& str);
    static unsigned int JenkinsHash(const string& str);
    static unsigned int PRHash(const string& str);
};


unsigned int ScopeTable::SDBMHash(const string& str) {
    unsigned int hash = 0;
    unsigned int len = str.length();
    for (unsigned int i = 0; i < len; ++i) {
        hash = ((unsigned char)str[i] + (hash << 6) + (hash << 16) - hash) % TABLE_SIZE;
    }
    return hash;
}



// http://www.cse.yorku.ca/~oz/hash.html
unsigned int ScopeTable :: hash_djb2(const string& str) {
    unsigned long hash = 5381;
    for (char ch : str) {
        hash = ((hash << 5) + hash + ch) % TABLE_SIZE; 
    }
    return hash;
}



// source :: https://cp-algorithms.com/string/string-hashing.html
unsigned int ScopeTable ::PRHash(const string& str)
{
    const int p = 97;
    unsigned int hash_value = 0;
    long long p_pow = 1;
    for (char c : str)
    {
        int char_val = static_cast<unsigned char>(c);
        hash_value = (hash_value + char_val * p_pow) % TABLE_SIZE;
        p_pow = (p_pow * p) % TABLE_SIZE;
    }
    return hash_value;
}


// Wikipedia - Fowler–Noll–Vo hash function
unsigned int ScopeTable::FNV1aHash(const string& str) {
    const unsigned int fnv_prime = 0x01000193;
    unsigned int hash = 0x811C9DC5;
    for (char c : str) {
        hash ^= static_cast<unsigned char>(c);
        hash *= fnv_prime;
    }
    return hash % TABLE_SIZE;
}



// http://burtleburtle.net/bob/hash/doobs.html
unsigned int ScopeTable :: JenkinsHash(const string& str) {
    unsigned int hash = 0;
    
    for (char c : str) {
        hash += (unsigned char)c;
        hash += (hash << 10);
        hash ^= (hash >> 6);
    }
    
    hash += (hash << 3);
    hash ^= (hash >> 11);
    hash += (hash << 15);
    
    return hash % TABLE_SIZE;
}

ScopeTable::ScopeTable(int id, ScopeTable* parent,HashFunction hashFunc) {
    this->id = id;
    this->parent = parent;
    this->table = NULL;
    this->child = NULL;
    this ->collision = 0;
    this->hashFunc = hashFunc;
    table = new SymbolInfo*[TABLE_SIZE]();
}


ScopeTable::~ScopeTable() {
    for (int i = 0; i < TABLE_SIZE; ++i) {
        SymbolInfo* curr = table[i];
        while (curr) {
            SymbolInfo* tmp = curr;
            curr = curr->next;
            delete tmp;
        }
    }
    delete[] table;
}

int ScopeTable::getId() const { 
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

void ScopeTable :: setId(int id) {
    this->id = id;
}

void ScopeTable::setParent(ScopeTable* parent) {
    this->parent = parent;
}

void ScopeTable :: setCollision( unsigned int collision){
    this->collision = collision;
}

unsigned int ScopeTable :: getCollision(){
    return this-> collision;
}


bool ScopeTable::insert(string name, string type, string composite) {
    unsigned int bucket_no = this->hashFunc(name);
    // cout << "\tInserting <" << name << "," << type;
    // cout << "\t[Hash] '" << name << "' hashed to: " << bucket_no << endl;

    SymbolInfo* newS = new SymbolInfo(name, type);
    newS->compositeType = composite;
    
    // It is used to if there is any bucket empty or not 
    // If the bucket is empty, insert the new symbol directly
    if (table[bucket_no] == NULL) {
        table[bucket_no] = newS;
        cout << "\tInserted in ScopeTable# " << id << " at position " << bucket_no + 1 << ", 1" << endl;
        return true;
    }
   
    SymbolInfo* prev = NULL;
    SymbolInfo* curr = table[bucket_no];
    int pos = 1;
    //if the bucket is not empty we check the linked list and terverse it   
    //it is used to check if the name is already present in the table or not
    while (curr != NULL) {
        if (curr->name == name) {
            delete newS; 
            return false;
        }
        prev = curr;
        curr = curr->next;
        ++pos;
    }
    //we insert the new symbol at the end of the linked list and
    //we will also insert the composite type if it is present
    prev->next = newS;
    cout << "\tInserted in ScopeTable# " << id << " at position " << bucket_no + 1 << ", " << pos << endl;
    //  cout << "\t[Collision] Hash value of '" << name << "' is " << bucket_no <</*<< endl;
    this->collision++;
    return true;
}

//we use it to check if the name is present in the table or not 
//and if found we return the pointer to the symbol
SymbolInfo* ScopeTable::lookup(string name, int& bucket_no, int& pos) {
    bucket_no = this->hashFunc(name);
    SymbolInfo* curr = table[bucket_no];
    pos = 1;
    while (curr) {
        if (curr->name == name){
             return curr;
        }
        curr = curr->next;
        ++pos;
    }
    return NULL; 
}

bool ScopeTable::deleteSymbol(string name) {
    unsigned int bucket_no = this->hashFunc(name);
    
    // we use this to handle special case for empty bucket
    if (table[bucket_no] == NULL) {
        return false;
    }
    
    // here we have handled the first element in bucket
    // if the first element matches, delete it
    // and update the head of the linked list
    // and also we will print the position of the element
    if (table[bucket_no]->name == name) {
        SymbolInfo* temp = table[bucket_no];
        table[bucket_no] = table[bucket_no]->next;
        delete temp;
        cout << "\tDeleted '" << name << "' from ScopeTable# " << id << " at position " << bucket_no + 1 << ", 1" << endl;
        return true;
    }
    
    //now we will start to search the rest of the bucket list strating from position 2
    //as we already have checked the first element
    int pos = 2; 
    SymbolInfo* curr = table[bucket_no]->next;
    SymbolInfo* previous = table[bucket_no];
    
    while (curr != NULL) {
        if (curr->name == name) {
            previous->next = curr->next;
            delete curr;
            cout << "\tDeleted '" << name << "' from ScopeTable# " << id << " at position " << bucket_no + 1 << ", " << pos << endl;
            return true;
        }
        previous = curr;
        curr = curr->next;
        ++pos;
    }
    return false;
}


void ScopeTable::print(const string& indent = "") const {
    cout << indent << "\tScopeTable# " << id << endl;
    for (int i = 0; i < TABLE_SIZE; ++i) {
        SymbolInfo* curr = table[i];
        if (curr != NULL) {
            cout << indent << "\t" << i + 1 << "--> ";          //we print the buckeet number 
            bool isFirst = true;                                // Flag to check if it's the first symbol in the bucket
                                                                // Iterate through the linked list in the bucket
                                                                // Print each symbol in the bucket
            for (; curr != NULL; curr = curr->next) {
                if (!isFirst) {
                    cout << " ";
                }
                isFirst = false;
                cout << "<" << curr->name << "," << curr->type; //we print the symlbol name and type
                if (!curr->compositeType.empty()) {               //and there information and the composite type if it is present
                    cout << "," << curr->compositeType;
                }
                
                cout << ">";
            }
            cout << endl;
        } else {
            // Print empty bucket indicator
            cout << indent << "\t" << i + 1 << "--> " << endl;
        }
    }
}

#pragma once
#include <iostream>
#include <string>
#include <vector>
#include <fstream>
#include <map>

using namespace std;

typedef unsigned int (*HashFunction)(const char*);

enum class type {
    INT,
    FLOAT,
    VOID,
    INT_ARRAY,
    FLOAT_ARRAY,
    FUNCTION,
    FUNCTION_DECLARATION,
    NOT_FOUND
};

class SymbolInfo {
private:
    string name;
    type symbolType;
    type returnType;
    vector<type> paramTypes;
    SymbolInfo* next;
    
public:
    SymbolInfo(string name, type symbolType) 
        : name(name), symbolType(symbolType), returnType(type::NOT_FOUND), next(nullptr) {}
        
    SymbolInfo(string name, type symbolType, type returnType, type* paramArr = nullptr, int paramCount = 0)
        : name(name), symbolType(symbolType), returnType(returnType), next(nullptr) {
        if (paramArr && paramCount > 0) {
            paramTypes.assign(paramArr, paramArr + paramCount);
        }
    }

    string getName() const {
         return name; 
        }
    type getType() const { 
        return symbolType; 
    }
    type getReturnType() const { 
        return returnType; 
    }
    const vector<type>& getParamTypes() const { 
        return paramTypes; 
    }
    int getParamCount() const { 
        return paramTypes.size(); 
    }
    SymbolInfo* getNext() const { 
        return next; 
    }
    void setNext(SymbolInfo* next) { 
        this->next = next; 
    }
    type* getParamTypesArr() const {
         return paramTypes.empty() ? nullptr : const_cast<type*>(paramTypes.data()); 
        }
};

class ScopeTable {
private:
    string id;
    int bucketSize;
    SymbolInfo** table;
    ScopeTable* parent;
    ScopeTable* child;
    HashFunction hashFunc;

public:
    ScopeTable(string id, int bucketSize, ScopeTable* parent, HashFunction hashFunc);
    ~ScopeTable();
    
    string getId() const { 
        return id; 
    }
    ScopeTable* getParent() const { 
        return parent; 
    }
    ScopeTable* getChild() const { 
        return child; 
    }
    void setChild(ScopeTable* child) { 
        this->child = child; 
    }
    int getBucketSize() const {
        return bucketSize;
    }
    bool insert(string name, type symbolType, type returnType = type::NOT_FOUND, 
               type* paramArr = nullptr, int paramCount = 0);
    SymbolInfo* lookup(string name);
    bool remove(string name);
    void print(ostream& out) const;
};

class SymbolTable {
private:
    ScopeTable* currentScope;
    int bucketSize;
    HashFunction hashFunc;
    int scopeCount;
    string currentScopePrefix;
    map<ScopeTable*, int> childScopeCount;

public:
    SymbolTable(int bucketSize, HashFunction hashFunc);
    ~SymbolTable();
    
    void enterScope();
    void exitScope();
    bool insert(string name, type symbolType, type returnType = type::NOT_FOUND, 
               type* paramArr = nullptr, int paramCount = 0);
    SymbolInfo* lookup(string name);
    SymbolInfo* lookupCurrent(string name);
    SymbolInfo* lookupFunction(string name, vector<type> argTypes, int argCount);
    type getType(string name);
    void printCurrentScope(ofstream& out);
    string printAllScopes();
    ScopeTable* getCurrentScope() { return currentScope; }
    void printAllScopesToFile(ofstream& out);
    int findScopeIndex(const string& scope_id);
};
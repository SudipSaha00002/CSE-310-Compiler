#include "2105152_symbol_table.hpp"
#include <sstream>
#include <map>

ScopeTable::ScopeTable(string id, int bucketSize, ScopeTable* parent, HashFunction hashFunc) 
    : id(id), bucketSize(bucketSize), parent(parent), hashFunc(hashFunc), child(nullptr) {
    table = new SymbolInfo*[bucketSize]();
}

ScopeTable::~ScopeTable() {
    for (int i = 0; i < bucketSize; i++) {
        SymbolInfo* curr = table[i];
        while (curr) {
            SymbolInfo* temp = curr;
            curr = curr->getNext();
            delete temp;
        }
    }
    delete[] table;
}

bool ScopeTable::insert(string name, type symbolType, type returnType, type* paramArr, int paramCount) {
    unsigned index = hashFunc(name.c_str()) % bucketSize;
    int position = 0;
    SymbolInfo* curr = table[index];
    
    while (curr) {
        if (curr->getName() == name) {
            return false;
        }
        if (!curr->getNext()) break;
        curr = curr->getNext();
    }
      
    SymbolInfo* newSymbol = new SymbolInfo(name, symbolType, returnType, paramArr, paramCount);
    if (curr) {
        curr->setNext(newSymbol);
    } else {
        table[index] = newSymbol;
    }
    std::cerr << "Inserted " << name << " into ScopeTable # " << id << " at bucket " << index << "\n";
    return true;
}


SymbolInfo* ScopeTable::lookup(string name) {
    unsigned index = hashFunc(name.c_str()) % bucketSize;
    SymbolInfo* curr = table[index];
    
    while (curr) {
        if (curr->getName() == name) {
            return curr;
        }
        curr = curr->getNext();
    }
    return nullptr;
}

bool ScopeTable::remove(string name) {
    unsigned index = hashFunc(name.c_str()) % bucketSize;
    SymbolInfo* curr = table[index];
    SymbolInfo* prev = nullptr;
    
    while (curr) {
        if (curr->getName() == name) {
            if (prev) {
                prev->setNext(curr->getNext());
            } else {
                table[index] = curr->getNext();
            }
            delete curr;
            return true;
        }
        prev = curr;
        curr = curr->getNext();
    }
    return false;
}

void ScopeTable::print(ostream& out) const {
    out << "ScopeTable # " << id << "\n";
    bool hasSymbols = false;
    for (int i = 0; i < bucketSize; i++) {
        if (table[i]) {
            hasSymbols = true;
            out << i << " --> ";
            SymbolInfo* curr = table[i];
            while (curr) {
                out << "< " << curr->getName() << " : ID >";
                curr = curr->getNext();
                if (curr) out << " ";
            }
            out << "\n";
        }
    }
}

// 
SymbolTable::SymbolTable(int bucketSize, HashFunction hashFunc) 
    : bucketSize(bucketSize), hashFunc(hashFunc), scopeCount(0) {
    currentScope = new ScopeTable("1", bucketSize, nullptr, hashFunc);
    type paramArr[] = {type::INT};
    // insert("printf", type::FUNCTION, type::INT, paramArr, 1);
    childScopeCount[currentScope] = 0;
}

SymbolTable::~SymbolTable() {
    while (currentScope) {
        ScopeTable* parent = currentScope->getParent();
        delete currentScope;
        currentScope = parent;
    }
}

void SymbolTable::enterScope() {
    childScopeCount[currentScope]++;
    string newId = currentScope->getId() + "." + to_string(childScopeCount[currentScope]);
    ScopeTable* newScope = new ScopeTable(newId, bucketSize, currentScope, hashFunc);
    currentScope->setChild(newScope);
    currentScope = newScope;
    childScopeCount[currentScope] = 0;
}

void SymbolTable::exitScope() {
    if (!currentScope) return;
    ScopeTable* parent = currentScope->getParent();
    delete currentScope;
    currentScope = parent;
}

bool SymbolTable::insert(string name, type symbolType, type returnType, type* paramArr, int paramCount) {
    return currentScope->insert(name, symbolType, returnType, paramArr, paramCount);
}

SymbolInfo* SymbolTable::lookup(string name) {
    ScopeTable* scope = currentScope;
    while (scope) {
        SymbolInfo* symbol = scope->lookup(name);
        if (symbol) return symbol;
        scope = scope->getParent();
    }
    return nullptr;
}

SymbolInfo* SymbolTable::lookupCurrent(string name) {
    return currentScope->lookup(name);
}

SymbolInfo* SymbolTable::lookupFunction(string name, vector<type> argTypes, int argCount) {
    SymbolInfo* func = lookup(name);
    if (!func || (func->getType() != type::FUNCTION && func->getType() != type::FUNCTION_DECLARATION)) {
        return nullptr;
    }
    if (func->getParamCount() != argCount || argTypes.size() != func->getParamCount()) {
        return nullptr;
    }
    const vector<type>& paramTypes = func->getParamTypes();
    for (size_t i = 0; i < argCount; i++) {
        if (paramTypes[i] != argTypes[i]) {
            return nullptr;
        }
    }
    return func;
}

type SymbolTable::getType(string name) {
    SymbolInfo* symbol = lookup(name);
    return symbol ? symbol->getType() : type::NOT_FOUND;
}

void SymbolTable::printCurrentScope(ofstream& out) {
    currentScope->print(out);
}

string SymbolTable::printAllScopes() {
    stringstream ss;
    ScopeTable* scope = currentScope;
    while (scope) {
        scope->print(ss);
        scope = scope->getParent();
    }
    return ss.str();
}

void SymbolTable::printAllScopesToFile(ofstream& out) {
    out << printAllScopes();
}
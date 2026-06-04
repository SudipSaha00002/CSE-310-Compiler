#pragma once
#include <string>
#include <iostream>
#include <fstream>
using namespace std;


class SymbolInfo {
    public:
        string name;
        string type;
        SymbolInfo* next;      //it is used to hanle collision 
        string compositeType;  //it is used to store extra parameters in a function
        void setName(string name);
        void setType(string type);
        void setCompositeType(string compositeType);
        string getName();
        string getType();
        SymbolInfo* getNext();
        string getCompositeType();
        void setNext(SymbolInfo* next);
    
        SymbolInfo(string name, string type); 
        ~SymbolInfo();
    };


    SymbolInfo::SymbolInfo(string name ,string type) {
        this->name = name;
        this->type = type;
        this->next = NULL;
    }

    void SymbolInfo::setName(string name) {
        this->name = name;
    }
    void SymbolInfo::setType(string type) {
        this->type = type;
    }
    void SymbolInfo::setCompositeType(string compositeType) {
        this->compositeType = compositeType;
    }
  
    string SymbolInfo::getName() {
        return this->name;
    }
    string SymbolInfo::getType() {
        return this->type;
    }
   
    SymbolInfo* SymbolInfo::getNext() {
        return this->next;
    }
    string SymbolInfo::getCompositeType() {
        return this->compositeType;
    }
    void SymbolInfo::setNext(SymbolInfo* next) {
        this->next = next;
    }

    SymbolInfo::~SymbolInfo() {}

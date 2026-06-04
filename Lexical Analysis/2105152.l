%option noyywrap

%x CHAR_STATE
%x STRING_STATE
%x SINGLE_COMMENT
%x MULTI_COMMENT

%{
#include<bits/stdc++.h>
#include "2105152_symbol_info.hpp"
#include "2105152_scope_table.hpp"
#include "2105152_symbol_table.hpp"
using namespace std;

int line_count = 1;
int error_count = 0;
int newLine = 0;

ofstream logout;
ofstream tokenout;



const int bucket_size = 7;

unsigned int sdbmHash(const char *p) {
    unsigned int hash = 0;
    auto *str = (unsigned char *) p;
    int c{};
    while ((c = *str++)) {
        hash = c + (hash << 6) + (hash << 16) - hash;
    }
    return hash;
}


SymbolTable *symbolTable = NULL;


bool insert_symbol(const string &name, const string &type) {
    if (!symbolTable) return false;
    try {
        SymbolInfo newSymbol(name, type);
        bool insertion_successful = symbolTable->insert(newSymbol, logout);
        // only print the scope table if insertion was successful
        if (insertion_successful) {
            symbolTable->printAll(logout);
        }
        return insertion_successful;
    } catch (const exception &e) {
        logout << "Error in insert_symbol: " << e.what() << endl;
        return false;
    }
}

void process_keyword(const char* token_name) {
    tokenout << "<" << token_name << "> ";
    logout << "Line no " << line_count << ": Token <" << token_name << "> Lexeme " << yytext << " found\n" << endl;
}

void process_operator(const char* token_type) {
    tokenout << "<" << token_type << ", " << yytext << "> ";
    logout << "Line no " << line_count << ": Token <" << token_type << "> Lexeme " << yytext << " found\n" << endl;
}

string inter_String;
string rawString;

string inter_char;
string rawChar;

string interpret_escape(const char* esc) {
    switch (esc[1]) {
        case 'a': return "\a";
        case 'b': return "\b";
        case 'f': return "\f";
        case 'n': return "\n";
        case 'r': return "\r";
        case 't': return "\t";
        case 'v': return "\v";
        case '0': return "\0";
        case '\'': return "\'";
        case '\\': return "\\";
        default: return esc;
    }
}

string comment;

%}

WHITESPACE [ \t\f\r\v]+ 
LETTER [a-zA-Z_]
DIGIT [0-9]
NEWLINE [\r]?\n
ALNUM [A-Za-z_0-9]
ESC_SEQ        \\([abfnrtv0\"\'\\])
ESCAPE_SEQ     \\(\\|\'|\"|a|b|f|n|r|t|v|0)
NEWLINE_SEQ    \\\r?\n
SINGLE_NEWLINE \r?\n


%%

{WHITESPACE} {}

{NEWLINE} {line_count++;}



"if"        { 
    process_keyword("IF"); 
}
"else"      { 
    process_keyword("ELSE"); 
}
"for"       { 
    process_keyword("FOR"); 
}
"while"     { 
    process_keyword("WHILE"); 
}
"do"        { 
    process_keyword("DO"); 
}
"break"     { 
    process_keyword("BREAK"); 
}
"int"       { 
    process_keyword("INT"); 
}
"char"      { 
    process_keyword("CHAR"); 
}
"float"     { 
    process_keyword("FLOAT"); 
}
"double"    { 
    process_keyword("DOUBLE"); 
}
"void"      { 
    process_keyword("VOID"); 
}
"return"    { 
    process_keyword("RETURN"); 
}
"switch"    { 
    process_keyword("SWITCH"); 
}
"case"      { 
    process_keyword("CASE"); 
}
"default"   { 
    process_keyword("DEFAULT"); 
}
"continue"  { 
    process_keyword("CONTINUE"); 
}
"goto"     { 
    process_keyword("GOTO"); 
}
"long"      { 
    process_keyword("LONG"); 
}
"short"     { 
    process_keyword("SHORT"); 
}
"unsigned"  { 
    process_keyword("UNSIGNED"); 
}
"static"    { 
    process_keyword("STATIC"); 
}



{DIGIT}+    {
            tokenout<<"<CONST_INT, "<<yytext<<"> ";
            logout<<"Line no "<< line_count <<": Token " <<"<CONST_INT>"<<" Lexeme "<<yytext<<" found\n"<<endl;
            insert_symbol(yytext, "CONST_INT");
            // symbolTable->printAll(logout);
        }


{DIGIT}+(\.{DIGIT}+)?([eE][+-]?{DIGIT}+)?    {
    string original = yytext;

    tokenout<<"<CONST_FLOAT, "<< original <<"> ";
    logout<<"Line no "<< line_count <<": Token <CONST_FLOAT> Lexeme "<<original<<" found\n"<<endl;
    insert_symbol(original, "CONST_FLOAT");
    //  symbolTable->printAll(logout);
}


{DIGIT}*(\.{DIGIT}+)\.[0-9\.Ee+-]*(\.)* {
    error_count++;
    logout<<"Error at line no "<< line_count <<": Too many decimal points "<<yytext<<"\n"<<endl;
}

([0-9]*(\.[0-9]*)?[Ee][+-]?[0-9]*[0-9\.Ee+-]*(\.)*)|([0-9]+\.) {
    error_count++;
    logout<<"Error at line no "<< line_count <<": Ill formed number "<<yytext<<"\n"<<endl;
}

{LETTER}{ALNUM}*    {
        tokenout<<"<ID, "<<yytext<<"> ";
        logout<<"Line no "<< line_count <<": Token " <<"<ID>"<<" Lexeme "<<yytext<<" found\n"<<endl;
        insert_symbol(yytext, "ID");
        //  symbolTable->printAll(logout);
}

{DIGIT}*(\.{DIGIT}+)?(E[+-]?{DIGIT}+)?{LETTER}{ALNUM}* {
    error_count++;
    logout<<"Error at line no "<< line_count <<": Invalid prefix on ID or invalid suffix on Number "<<yytext<<"\n"<<endl;
}

"+"|"-"                   { 
    process_operator("ADDOP"); 
    }
"*"|"/"|"%"               { 
    process_operator("MULOP"); 
    }
"++"|"--"                 { 
    process_operator("INCOP"); 
    }
"<"|"<="|">"|">="|"=="|"!=" { 
    process_operator("RELOP"); 
}
"="                       { 
    process_operator("ASSIGNOP"); 
    }
"&&"|"||"                 { 
    process_operator("LOGICOP"); 
    }
"!"                       { 
    process_operator("NOT"); 
    }

"("                       { 
    process_operator("LPAREN"); 
    }
")"                       { 
    process_operator("RPAREN"); 
    }

"{"                       { 
                            process_operator("LCURL");
                            symbolTable->enter_scope();
                          }
"}"                       { 
                            process_operator("RCURL");
                            symbolTable->exit_scope();
                          }

"["                       { 
    process_operator("LTHIRD"); 
    }
"]"                       { 
    process_operator("RTHIRD"); 
    }
","                       { 
    process_operator("COMMA"); 
    }
";"                       { 
    process_operator("SEMICOLON"); 
    }





\'  {
    BEGIN(CHAR_STATE);
    inter_char.clear();
    rawChar.clear();
}


\"  {
    BEGIN(STRING_STATE);
    inter_String.clear();
    rawString.clear();
    newLine = 0;
}


\/\/  {
    BEGIN(SINGLE_COMMENT);
    comment.clear();
    comment += "//";
    newLine = 0;
}

\/\*  {
    BEGIN(MULTI_COMMENT);
    comment.clear();
    comment += "/*";
    newLine = 0;
}


<CHAR_STATE>{
    {ESCAPE_SEQ}  {
    string escaped = interpret_escape(yytext);
    inter_char += escaped;
    rawChar += yytext;
    }

    \' {
        string output = "'"  + rawChar + "'";

        if(inter_char.empty()) {
        if(rawChar == "\\0") {
                tokenout << "<CONST_CHAR, " << inter_char << "> ";
                logout << "Line no " << line_count << ": Token <CONST_CHAR> Lexeme " << output  << " found --> <CONST_CHAR, " << inter_char << ">\n" << endl;
                symbolTable->insert(SymbolInfo(output, "CONST_CHAR"), logout);
                symbolTable->printAll(logout);
            } else {
                error_count++;
                logout << "Error at line no " << line_count << ": Empty character constant error " << output << "\n" << endl;
            }
        } else if(inter_char.size() == 1){
            tokenout << "<CONST_CHAR, " << inter_char << "> ";
            logout << "Line no " << line_count << ": Token <CONST_CHAR> Lexeme " << output  << " found --> <CONST_CHAR, " << inter_char << ">\n" << endl;

            symbolTable->insert(SymbolInfo(output, "CONST_CHAR"), logout);
            symbolTable->printAll(logout);
        } else {
            error_count++;
            logout << "Error at line no " << line_count << ": Multi character constant error " << output << "\n" << endl;
        }

        BEGIN(INITIAL);
    }

    {NEWLINE} {
        string output = "'"+ rawChar;

        error_count++;
        logout << "Error at line no " << line_count << ": Unterminated character " << output << "\n" << endl;

        line_count++;
        BEGIN(INITIAL);
    }

    <<EOF>> {
        string output = "'" + rawChar;

        error_count++;
        logout << "Error at line no " << line_count << ": Unterminated character "  << output << "\n" << endl;

        BEGIN(INITIAL);
    }

    . {
        inter_char += yytext[0];
        rawChar += yytext[0];
    }
}


<STRING_STATE>{
    {ESCAPE_SEQ} {
        string escaped = interpret_escape(yytext);
    inter_String += escaped;
    rawString += yytext;
    }

    \\\r\n {
        newLine++;
        rawString += "\\\r\n";
    }

    \\\n {
        newLine++;
        rawString += "\\\n";
    }

 \" {
    string output = "\"" + rawString + "\"";  
    string tokenValue = inter_String;         
    
    
    size_t pos = 0;
    while ((pos = tokenValue.find("\\\"", pos)) != string::npos) {
        tokenValue.replace(pos, 2, "\"");
        pos += 1;
    }
    
    tokenout << "<STRING, " << tokenValue << "> ";
    logout << "Line no " << line_count << ": Token <STRING> Lexeme " << output << " found --> <STRING, " << tokenValue << ">\n" << endl;
    
    line_count += newLine;
    newLine = 0;
    
    BEGIN(INITIAL);
}

    {NEWLINE} {
        error_count++;
        logout << "Error at line no " << line_count << ": Unterminated string \"" << rawString << "\n" << endl;

        line_count += newLine + 1;  
        newLine = 0;

        BEGIN(INITIAL);
    }

    <<EOF>> {
        error_count++;
        logout << "Error at line no " << line_count << ": Unterminated string \"" << rawString << "\n" << endl;

        line_count += newLine;
        newLine = 0;
        
        BEGIN(INITIAL);
    }

    . {
        inter_String += yytext[0];
        rawString += yytext[0];
    }
}


<SINGLE_COMMENT>{
    \\\r\n {
        newLine++;
        comment += "\\\r\n";
    }

    \\\n {
        newLine++;
        comment += "\\\n";
    }

    {NEWLINE} {
        logout << "Line no " << line_count << ": Token <COMMENT> Lexeme " << comment << " found\n" << endl;
        
        line_count += newLine + 1;  
        newLine = 0;
        
        BEGIN(INITIAL);
    }

    <<EOF>> {
        logout << "Line no " << line_count << ": Token <COMMENT> Lexeme " << comment << " found\n" << endl;

        line_count += newLine;
        newLine = 0;
        
        BEGIN(INITIAL);
    }

    \\ {
        comment += "\\";
    }

    . {
        comment += yytext[0];
    }
}


<MULTI_COMMENT>{
    \*\/ {
        comment += "*/";
        logout << "Line no " << line_count << ": Token <COMMENT> Lexeme " << comment << " found\n" << endl;
        
        line_count += newLine;
        newLine = 0;
        
        BEGIN(INITIAL);
    }

    \r {
        comment += "\r";
    }

    \n {
        newLine++;
        comment += "\n";
    }

    <<EOF>> {
        error_count++;
        logout << "Error at line no " << line_count << ": Unterminated comment " << comment << "\n" << endl;
        
        line_count += newLine;
        newLine = 0;
        
        BEGIN(INITIAL);
    }

    . {
        comment += yytext[0];
    }
}


. {
    error_count++;
    logout << "Error at line no " << line_count << ": Unrecognized character " << yytext << "\n" << endl;
}


%%

int main(int argc, char *argv[]){
    
    if(argc!=2){
        printf("Please provide input file name and try again\n");
        return 0;
    }
    
    FILE *fin=fopen(argv[1],"r");
    if(fin==NULL){
        printf("Cannot open specified file\n");
        return 0;
    }

    tokenout.open("2105152_token.txt");
    logout.open("2105152_log.txt");
    
    symbolTable = new SymbolTable(bucket_size, sdbmHash);

    yyin = fin;
    yylex();
    fclose(yyin);

    symbolTable->printAll(logout);

    logout<<"Total lines: "<<line_count<<endl;
    logout<<"Total errors: "<<error_count<<endl;

    tokenout.close();
    logout.close();
    
    delete symbolTable;

    return 0;
}


//flex 2105152.l
//g++ lex.yy.c -o lexer -ll
//./lexer input1.txt




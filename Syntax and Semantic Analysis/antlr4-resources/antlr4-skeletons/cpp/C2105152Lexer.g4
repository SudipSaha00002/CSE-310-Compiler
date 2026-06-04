lexer grammar C2105152Lexer;

@header {
#include <iostream>
#include <fstream>
#include <string>
extern std::ofstream lexLogFile;
extern std::ofstream errorFile;
extern int error_count;
extern void logError(int line, const std::string& message);
}

@members {
void writeIntoLexLogFile(const std::string &message) {
    if (!lexLogFile.is_open()) {
        lexLogFile.open("output/lexerLog.txt", std::ios::app);
        if (!lexLogFile) {
            std::cerr << "Error opening lexerLog.txt" << std::endl;
            return;
        }
    }
    lexLogFile << message << "\n";
    lexLogFile.flush();
}

void reportError(const std::string& msg) {
    error_count++;
    logError(getLine(), msg);
}
}


LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;


STRING
    : '"' ( '\\' . | ~["\\\r\n] )* '"' 
    { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <STRING> Lexeme " + getText()); }
    ;


WS : [ \t\f\r\n]+ -> skip ;


IF       : 'if'       { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <IF> Lexeme " + getText()); };
ELSE     : 'else'     { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <ELSE> Lexeme " + getText()); };
FOR      : 'for'      { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <FOR> Lexeme " + getText()); };
WHILE    : 'while'    { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <WHILE> Lexeme " + getText()); };
PRINTLN  : 'println'  { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <PRINTLN> Lexeme " + getText()); };
RETURN   : 'return'   { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <RETURN> Lexeme " + getText()); };
INT      : 'int'      { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <INT> Lexeme " + getText()); };
FLOAT    : 'float'    { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <FLOAT> Lexeme " + getText()); };
VOID     : 'void'     { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <VOID> Lexeme " + getText()); };

LPAREN   : '('        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <LPAREN> Lexeme " + getText()); };
RPAREN   : ')'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <RPAREN> Lexeme " + getText()); };
LCURL    : '{'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <LCURL> Lexeme " + getText()); };
RCURL    : '}'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <RCURL> Lexeme " + getText()); };
LTHIRD   : '['        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <LTHIRD> Lexeme " + getText()); };
RTHIRD   : ']'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <RTHIRD> Lexeme " + getText()); };
SEMICOLON: ';'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <SEMICOLON> Lexeme " + getText()); };
COMMA    : ','        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <COMMA> Lexeme " + getText()); };
COLON    : ':'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <COLON> Lexeme " + getText()); };
GOTO     : 'goto'     { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <GOTO> Lexeme " + getText()); };
ADDOP    : [+\-]      { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <ADDOP> Lexeme " + getText()); };
MULOP    : [*/%]      { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <MULOP> Lexeme " + getText()); };
INCOP    : '++'       { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <INCOP> Lexeme " + getText()); };
DECOP    : '--'       { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <DECOP> Lexeme " + getText()); };
NOT      : '!'        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <NOT> Lexeme " + getText()); };
RELOP    : '<=' | '==' | '>=' | '>' | '<' | '!=' 
         { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <RELOP> Lexeme " + getText()); };
LOGICOP  : '&&' | '||' 
         { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <LOGICOP> Lexeme " + getText()); };
ASSIGNOP : '='        { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <ASSIGNOP> Lexeme " + getText()); };


ID       : [a-zA-Z_][a-zA-Z0-9_]* 
         { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <ID> Lexeme " + getText()); };
CONST_INT: [0-9]+ 
         { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <CONST_INT> Lexeme " + getText()); };
CONST_FLOAT 
         : ([0-9]+ ('.' [0-9]*)? ([Ee][+\-]? [0-9]+)? 
           | '.' [0-9]+ 
           | [0-9]+ '.') 
         { writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <CONST_FLOAT> Lexeme " + getText()); };


ERROR    : . 
         { 
             reportError("Unrecognized character " + getText());
             writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <ERROR> Lexeme " + getText());
         } -> channel(HIDDEN);

ERROR_CHAR
    :  . 
    { 
        reportError("Unrecognized character " + getText());
        writeIntoLexLogFile("Line# " + std::to_string(getLine()) + ": Token <ERROR> Lexeme " + getText());
    } -> channel(HIDDEN)
    ;
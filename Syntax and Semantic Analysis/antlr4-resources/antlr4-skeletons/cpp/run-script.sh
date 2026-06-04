#!/bin/bash


mkdir -p output


rm -f *.o Ctester.out
rm -f output/*.txt


antlr4 -v 4.13.2 -Dlanguage=Cpp C2105152Lexer.g4
antlr4 -v 4.13.2 -Dlanguage=Cpp C2105152Parser.g4


g++ -std=c++17 -I. -I/usr/local/include/antlr4-runtime \
    -c C2105152Lexer.cpp C2105152Parser.cpp Ctester.cpp 2105152_symbol_table.cpp

g++ -std=c++17 C2105152Lexer.o C2105152Parser.o Ctester.o 2105152_symbol_table.o \
    -L/usr/local/lib -lantlr4-runtime -o Ctester.out

if [ -f "./Ctester.out" ]; then
    ./Ctester.out "$1"
else
    echo "Error: Compilation failed"
    exit 1
fi
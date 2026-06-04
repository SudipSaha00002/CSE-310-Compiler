// Generated from /home/shivm/Documents/codes/buet/3-1/CSE-310/Offline-4_2/src/main/antlr4/C2105152Parser.g4 by ANTLR 4.13.2
// package com.example.mylang;

import java.io.BufferedWriter;
import java.io.IOException;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link C2105152Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface twoPassvisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(C2105152Parser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(C2105152Parser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#unit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnit(C2105152Parser.UnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#func_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_declaration(C2105152Parser.Func_declarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#func_definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_func_def(C2105152Parser.func_def ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#parameter_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter_list(C2105152Parser.Parameter_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(C2105152Parser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#compound_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_com_stat(C2105152Parser.com_stat ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#var_declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_var_dec(C2105152Parser.var_dec ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#type_specifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_specifier(C2105152Parser.Type_specifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#declaration_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration_list(C2105152Parser.Declaration_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(C2105152Parser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#statements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_stats(C2105152Parser.StatementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_stat(C2105152Parser.stat ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#expression_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_exp_statement(C2105152Parser.Expression_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(C2105152Parser.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_exp(C2105152Parser.exp ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#logic_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_logic_exp(C2105152Parser.logic_exp ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#rel_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_rel_exp(C2105152Parser.rep_exp ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#simple_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_simple_exp(C2105152Parser.simple_exp ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_term(C2105152Parser.term ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#unary_expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_unary_exp(C2105152Parser.unary_exp ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitor_factor(C2105152Parser.factor ctx);
	/**
	 * Visit a parse tree produced by {@link C2105152Parser#argument_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument_list(C2105152Parser.Argument_listContext ctx);
}
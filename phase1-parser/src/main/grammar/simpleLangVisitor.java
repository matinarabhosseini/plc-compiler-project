// Generated from c:/Users/saeed/Desktop/Template/src/main/grammar/simpleLang.g4 by ANTLR 4.13.1

    package main.grammar;
    import main.ast.*;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link simpleLangParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface simpleLangVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(simpleLangParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#topLevelDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTopLevelDeclaration(simpleLangParser.TopLevelDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#moduleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleDeclaration(simpleLangParser.ModuleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#structDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStructDeclaration(simpleLangParser.StructDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#idList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdList(simpleLangParser.IdListContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#moduleMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleMember(simpleLangParser.ModuleMemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#structMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStructMember(simpleLangParser.StructMemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#visibility}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVisibility(simpleLangParser.VisibilityContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDeclaration(simpleLangParser.FieldDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(simpleLangParser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(simpleLangParser.ConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(simpleLangParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(simpleLangParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#typeOrVoid}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeOrVoid(simpleLangParser.TypeOrVoidContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#typeSpec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeSpec(simpleLangParser.TypeSpecContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#primitiveType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimitiveType(simpleLangParser.PrimitiveTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#constructedType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructedType(simpleLangParser.ConstructedTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(simpleLangParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(simpleLangParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(simpleLangParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#variableType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableType(simpleLangParser.VariableTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#assignmentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentStatement(simpleLangParser.AssignmentStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#lvalue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLvalue(simpleLangParser.LvalueContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#outputStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutputStatement(simpleLangParser.OutputStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(simpleLangParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(simpleLangParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(simpleLangParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(simpleLangParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(simpleLangParser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#forUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForUpdate(simpleLangParser.ForUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#assignmentNoSemi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentNoSemi(simpleLangParser.AssignmentNoSemiContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#variableDeclarationNoSemi}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarationNoSemi(simpleLangParser.VariableDeclarationNoSemiContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#breakStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatement(simpleLangParser.BreakStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#continueStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatement(simpleLangParser.ContinueStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(simpleLangParser.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#argumentList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentList(simpleLangParser.ArgumentListContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(simpleLangParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrExpression(simpleLangParser.LogicalOrExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndExpression(simpleLangParser.LogicalAndExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#equalityExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpression(simpleLangParser.EqualityExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpression(simpleLangParser.RelationalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpression(simpleLangParser.AdditiveExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeExpression(simpleLangParser.MultiplicativeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#unaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpression(simpleLangParser.UnaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#postfixExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixExpression(simpleLangParser.PostfixExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#callSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallSuffix(simpleLangParser.CallSuffixContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(simpleLangParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link simpleLangParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(simpleLangParser.LiteralContext ctx);
}
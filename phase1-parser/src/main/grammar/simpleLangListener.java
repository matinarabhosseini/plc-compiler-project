// Generated from c:/Users/saeed/Desktop/Template/src/main/grammar/simpleLang.g4 by ANTLR 4.13.1

    package main.grammar;
    import main.ast.*;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link simpleLangParser}.
 */
public interface simpleLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(simpleLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(simpleLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#topLevelDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterTopLevelDeclaration(simpleLangParser.TopLevelDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#topLevelDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitTopLevelDeclaration(simpleLangParser.TopLevelDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#moduleDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterModuleDeclaration(simpleLangParser.ModuleDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#moduleDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitModuleDeclaration(simpleLangParser.ModuleDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#structDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterStructDeclaration(simpleLangParser.StructDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#structDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitStructDeclaration(simpleLangParser.StructDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#idList}.
	 * @param ctx the parse tree
	 */
	void enterIdList(simpleLangParser.IdListContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#idList}.
	 * @param ctx the parse tree
	 */
	void exitIdList(simpleLangParser.IdListContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#moduleMember}.
	 * @param ctx the parse tree
	 */
	void enterModuleMember(simpleLangParser.ModuleMemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#moduleMember}.
	 * @param ctx the parse tree
	 */
	void exitModuleMember(simpleLangParser.ModuleMemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#structMember}.
	 * @param ctx the parse tree
	 */
	void enterStructMember(simpleLangParser.StructMemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#structMember}.
	 * @param ctx the parse tree
	 */
	void exitStructMember(simpleLangParser.StructMemberContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#visibility}.
	 * @param ctx the parse tree
	 */
	void enterVisibility(simpleLangParser.VisibilityContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#visibility}.
	 * @param ctx the parse tree
	 */
	void exitVisibility(simpleLangParser.VisibilityContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFieldDeclaration(simpleLangParser.FieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFieldDeclaration(simpleLangParser.FieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(simpleLangParser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(simpleLangParser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(simpleLangParser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(simpleLangParser.ConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(simpleLangParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(simpleLangParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(simpleLangParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(simpleLangParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#typeOrVoid}.
	 * @param ctx the parse tree
	 */
	void enterTypeOrVoid(simpleLangParser.TypeOrVoidContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#typeOrVoid}.
	 * @param ctx the parse tree
	 */
	void exitTypeOrVoid(simpleLangParser.TypeOrVoidContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#typeSpec}.
	 * @param ctx the parse tree
	 */
	void enterTypeSpec(simpleLangParser.TypeSpecContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#typeSpec}.
	 * @param ctx the parse tree
	 */
	void exitTypeSpec(simpleLangParser.TypeSpecContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#primitiveType}.
	 * @param ctx the parse tree
	 */
	void enterPrimitiveType(simpleLangParser.PrimitiveTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#primitiveType}.
	 * @param ctx the parse tree
	 */
	void exitPrimitiveType(simpleLangParser.PrimitiveTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#constructedType}.
	 * @param ctx the parse tree
	 */
	void enterConstructedType(simpleLangParser.ConstructedTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#constructedType}.
	 * @param ctx the parse tree
	 */
	void exitConstructedType(simpleLangParser.ConstructedTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(simpleLangParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(simpleLangParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(simpleLangParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(simpleLangParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(simpleLangParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(simpleLangParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#variableType}.
	 * @param ctx the parse tree
	 */
	void enterVariableType(simpleLangParser.VariableTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#variableType}.
	 * @param ctx the parse tree
	 */
	void exitVariableType(simpleLangParser.VariableTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentStatement(simpleLangParser.AssignmentStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#assignmentStatement}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentStatement(simpleLangParser.AssignmentStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#lvalue}.
	 * @param ctx the parse tree
	 */
	void enterLvalue(simpleLangParser.LvalueContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#lvalue}.
	 * @param ctx the parse tree
	 */
	void exitLvalue(simpleLangParser.LvalueContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#outputStatement}.
	 * @param ctx the parse tree
	 */
	void enterOutputStatement(simpleLangParser.OutputStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#outputStatement}.
	 * @param ctx the parse tree
	 */
	void exitOutputStatement(simpleLangParser.OutputStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(simpleLangParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(simpleLangParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(simpleLangParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(simpleLangParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(simpleLangParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(simpleLangParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(simpleLangParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(simpleLangParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(simpleLangParser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(simpleLangParser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void enterForUpdate(simpleLangParser.ForUpdateContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void exitForUpdate(simpleLangParser.ForUpdateContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#assignmentNoSemi}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentNoSemi(simpleLangParser.AssignmentNoSemiContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#assignmentNoSemi}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentNoSemi(simpleLangParser.AssignmentNoSemiContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#variableDeclarationNoSemi}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarationNoSemi(simpleLangParser.VariableDeclarationNoSemiContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#variableDeclarationNoSemi}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarationNoSemi(simpleLangParser.VariableDeclarationNoSemiContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatement(simpleLangParser.BreakStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatement(simpleLangParser.BreakStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatement(simpleLangParser.ContinueStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatement(simpleLangParser.ContinueStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(simpleLangParser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(simpleLangParser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void enterArgumentList(simpleLangParser.ArgumentListContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#argumentList}.
	 * @param ctx the parse tree
	 */
	void exitArgumentList(simpleLangParser.ArgumentListContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(simpleLangParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(simpleLangParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrExpression(simpleLangParser.LogicalOrExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrExpression(simpleLangParser.LogicalOrExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndExpression(simpleLangParser.LogicalAndExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndExpression(simpleLangParser.LogicalAndExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#equalityExpression}.
	 * @param ctx the parse tree
	 */
	void enterEqualityExpression(simpleLangParser.EqualityExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#equalityExpression}.
	 * @param ctx the parse tree
	 */
	void exitEqualityExpression(simpleLangParser.EqualityExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpression(simpleLangParser.RelationalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpression(simpleLangParser.RelationalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveExpression(simpleLangParser.AdditiveExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveExpression(simpleLangParser.AdditiveExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeExpression(simpleLangParser.MultiplicativeExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeExpression(simpleLangParser.MultiplicativeExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpression(simpleLangParser.UnaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpression(simpleLangParser.UnaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#postfixExpression}.
	 * @param ctx the parse tree
	 */
	void enterPostfixExpression(simpleLangParser.PostfixExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#postfixExpression}.
	 * @param ctx the parse tree
	 */
	void exitPostfixExpression(simpleLangParser.PostfixExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#callSuffix}.
	 * @param ctx the parse tree
	 */
	void enterCallSuffix(simpleLangParser.CallSuffixContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#callSuffix}.
	 * @param ctx the parse tree
	 */
	void exitCallSuffix(simpleLangParser.CallSuffixContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(simpleLangParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(simpleLangParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link simpleLangParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(simpleLangParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link simpleLangParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(simpleLangParser.LiteralContext ctx);
}
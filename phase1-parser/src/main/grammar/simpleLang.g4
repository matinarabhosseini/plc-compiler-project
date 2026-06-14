grammar simpleLang;

@header{
    package main.grammar;
    import main.ast.*;
}

program returns [Program programRet]
@init{
    $programRet = new Program();
}
    : topLevelDeclaration* EOF
    ;

topLevelDeclaration
    : moduleDeclaration
    | structDeclaration
    ;

moduleDeclaration
    : MODULE ID (INCLUDES idList)? BEGIN moduleMember* END
    ;

structDeclaration
    : STRUCT ID BEGIN structMember* END
    ;

idList
    : ID (COMMA ID)*
    ;

moduleMember
    : visibility? (fieldDeclaration | methodDeclaration | constructorDeclaration)
    ;

structMember
    : visibility? fieldDeclaration
    ;

visibility
    : PUBLIC
    | PRIVATE
    ;

fieldDeclaration
    : MUT? typeSpec ID SEMI
    ;

methodDeclaration
    : typeOrVoid ID LPAR parameterList? RPAR block
    ;

constructorDeclaration
    : ID LPAR parameterList? RPAR block
    ;

parameterList
    : parameter (COMMA parameter)*
    ;

parameter
    : MUT? typeSpec ID
    ;

typeOrVoid
    : typeSpec
    | VOID
    ;

typeSpec
    : primitiveType
    | constructedType
    | ID
    ;

primitiveType
    : INT
    | FLOAT
    | DOUBLE
    | CHAR
    | BOOL
    ;

constructedType
    : ID LPAR argumentList? RPAR
    ;

block
    : BEGIN statement* END
    ;

statement
    : variableDeclaration
    | assignmentStatement
    | outputStatement
    | returnStatement
    | ifStatement
    | whileStatement
    | forStatement
    | breakStatement
    | continueStatement
    | expressionStatement
    | block
    ;

variableDeclaration
    : MUT? variableType ID (ASSIGN expression)? SEMI
    ;

variableType
    : constructedType
    | primitiveType
    | ID
    ;

assignmentStatement
    : lvalue ASSIGN expression SEMI
    ;

lvalue
    : (THIS | ID) (DOT ID)*
    ;

outputStatement
    : OUTPUT expression SEMI
    ;

returnStatement
    : RETURN expression? SEMI
    ;

ifStatement
    : IF LPAR expression RPAR block
      (ELIF LPAR expression RPAR block)*
      (ELSE block)?
    ;

whileStatement
    : WHILE LPAR expression RPAR block
    ;

forStatement
    : FOR LPAR forInit? SEMI expression? SEMI forUpdate? RPAR block
    ;

forInit
    : assignmentNoSemi
    | variableDeclarationNoSemi
    ;

forUpdate
    : assignmentNoSemi
    ;

assignmentNoSemi
    : lvalue ASSIGN expression
    ;

variableDeclarationNoSemi
    : MUT? variableType ID (ASSIGN expression)?
    ;

breakStatement
    : BREAK SEMI
    ;

continueStatement
    : CONTINUE SEMI
    ;

expressionStatement
    : expression SEMI
    ;

argumentList
    : expression (COMMA expression)*
    ;

expression
    : logicalOrExpression
    ;

logicalOrExpression
    : logicalAndExpression (OR logicalAndExpression)*
    ;

logicalAndExpression
    : equalityExpression (AND logicalAndExpression)*
    ;

equalityExpression
    : relationalExpression ((EQ | NEQ) relationalExpression)*
    ;

relationalExpression
    : additiveExpression ((LT | GT | LE | GE) additiveExpression)*
    ;

additiveExpression
    : multiplicativeExpression ((PLUS | MINUS) multiplicativeExpression)*
    ;

multiplicativeExpression
    : unaryExpression ((STAR | DIV | MOD) unaryExpression)*
    ;

unaryExpression
    : MINUS unaryExpression
    | postfixExpression
    ;

postfixExpression
    : primary ((DOT ID) | callSuffix)*
    ;

callSuffix
    : LPAR argumentList? RPAR
    ;

primary
    : literal
    | THIS
    | ID
    | LPAR expression RPAR
    ;

literal
    : INT_VAL
    | FLOAT_VAL
    | CHAR_VAL
    | TRUE
    | FALSE
    ;

// Keywords
MODULE      : 'module';
STRUCT      : 'struct';
INCLUDES    : 'includes';
BEGIN       : 'begin';
END         : 'end';
PUBLIC      : 'public';
PRIVATE     : 'private';
MUT         : 'mut';
VOID        : 'void';
INT         : 'int';
FLOAT       : 'float';
DOUBLE      : 'double';
CHAR        : 'char';
BOOL        : 'bool';
IF          : 'if';
ELIF        : 'elif';
ELSE        : 'else';
WHILE       : 'while';
FOR         : 'for';
BREAK       : 'break';
CONTINUE    : 'continue';
RETURN      : 'return';
OUTPUT      : 'output';
THIS        : 'this';
TRUE        : 'true';
FALSE       : 'false';

// Symbols
LPAR        : '(';
RPAR        : ')';
SEMI        : ';';
COMMA       : ',';
DOT         : '.';
ASSIGN      : '=';
PLUS        : '+';
MINUS       : '-';
STAR        : '*';
DIV         : '/';
MOD         : '%';
EQ          : '==';
NEQ         : '!=';
LE          : '<=';
GE          : '>=';
LT          : '<';
GT          : '>';
AND         : '&&';
OR          : '||';

// Literals
FLOAT_VAL   : [0-9]+ '.' [0-9]+;
INT_VAL     : [0-9]+;
CHAR_VAL    : '\'' (~['\\\r\n] | '\\' .) '\'';

// Identifier
ID          : [a-zA-Z_][a-zA-Z0-9_]*;

// Whitespace & comments
WHITE_SPACE : [ \t\r\n]+ -> skip;
LINE_COMMENT: '//' ~[\r\n]* -> skip;
BLOCK_COMMENT: '/*' .*? '*/' -> skip;
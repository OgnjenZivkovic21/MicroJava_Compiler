package rs.ac.bg.etf.pp1;

import java_cup.runtime.Symbol;

%%

%{

	private Symbol new_symbol(int type){
		return new Symbol(type, yyline + 1,yycolumn);
	}
	
	private Symbol new_symbol(int type, Object value){
		return new Symbol(type, yyline + 1,yycolumn, value);
	}
%}

%cup
%line
%column

%xstate COMMENT

%eofval{
	return new_symbol(sym.EOF);
%eofval}

%%
" " 	{ }
"\n" 	{ }
"\b" 	{ }
"\t" 	{ }
"\f" 	{ }

"program"  { return new_symbol(sym.PROG, yytext());}
"break"    { return new_symbol(sym.BREAK, yytext());}
"else"     { return new_symbol(sym.ELSE, yytext());}
"if"       { return new_symbol(sym.IF, yytext());}
"new"      { return new_symbol(sym.NEW, yytext());}
"print"    { return new_symbol(sym.PRINT, yytext());}
"read"     { return new_symbol(sym.READ, yytext());}
"return"   { return new_symbol(sym.RETURN, yytext());}
"void"     { return new_symbol(sym.VOID, yytext());}
"continue" { return new_symbol(sym.CONTINUE, yytext());}
"for"      { return new_symbol(sym.FOR, yytext());}
"length"   { return new_symbol(sym.LENGTH, yytext());}
"switch"   { return new_symbol(sym.SWITCH, yytext());}
"case"     { return new_symbol(sym.CASE, yytext());}
"const"     { return new_symbol(sym.CONST, yytext());}
"enum"     { return new_symbol(sym.ENUM, yytext());}

"+"      { return new_symbol(sym.PLUS, yytext());}
"-"      { return new_symbol(sym.MINUS, yytext());}
"*"      { return new_symbol(sym.TIMES, yytext());}
"/"      { return new_symbol(sym.DIV, yytext());}
"%"      { return new_symbol(sym.MOD, yytext());}
"=="     { return new_symbol(sym.LOG_EQ, yytext());}
"!="     { return new_symbol(sym.LOG_NEQ, yytext());}
">"      { return new_symbol(sym.GREATER, yytext());}
">="     { return new_symbol(sym.GREATER_EQ, yytext());}
"<"      { return new_symbol(sym.LESS, yytext());}
"<="     { return new_symbol(sym.LESS_EQ, yytext());}
"&&"     { return new_symbol(sym.LOG_AND, yytext());}
"||"     { return new_symbol(sym.LOG_OR, yytext());}
"="      { return new_symbol(sym.EQUALS, yytext());}
"++"     { return new_symbol(sym.INC, yytext());}
"--"     { return new_symbol(sym.DEC, yytext());}
";"      { return new_symbol(sym.SEMI, yytext());}
":"      { return new_symbol(sym.COLON, yytext());}
","      { return new_symbol(sym.COMMA, yytext());}
"."      { return new_symbol(sym.DOT, yytext());}
"("      { return new_symbol(sym.PAREN_OP, yytext());}
")"      { return new_symbol(sym.PAREN_CL, yytext());}
"["      { return new_symbol(sym.BRACKETS_OP, yytext());}
"]"      { return new_symbol(sym.BRACKETS_CL, yytext());}
"{"      { return new_symbol(sym.BRACES_OP, yytext());}
"}"      { return new_symbol(sym.BRACES_CL, yytext());}
"?"      { return new_symbol(sym.Q_MARK, yytext());}

/*
"//"	         { yybegin(COMMENT);}
<COMMENT> .      { yybegin(COMMENT);}
<COMMENT> "\n" { yybegin(YYINITIAL);}
*/

"//".*             { /* skip line comment */ }

[0-9]+						  { return new_symbol(sym.NUMBER,new Integer(yytext()));}
"'"."'"						  { return new_symbol(sym.CHAR, new Character (yytext().charAt(1)));}
("true"|"false")			  { return new_symbol(sym.BOOL, yytext().equals("true") ? 1 : 0);}
([a-z]|[A-Z])[a-z|A-Z|0-9|_]* { return new_symbol(sym.IDENT, yytext());}

. 							  { System.err.println("Leksicka greska ("+yytext()+") u liniji "+(yyline+1)); }







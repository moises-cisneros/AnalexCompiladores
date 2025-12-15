package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

/**
 * Parser para la gramática:
 * Expr -> NUM S | NUM T
 * S -> + NUM T | λ
 * T -> - NUM S | λ
 *
 * Evalúa la expresión siguiendo la alternancia +/-, devolviendo un int.
 */
public class ParserExprBNF extends AbstractParser {

    public ParserExprBNF(Analex analex) {
        super(analex);
    }

    @Override
    public Object parse() {
        String res = expr();
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Entrada extra después de la expresión");
        }
        return res;
    }

    private String expr() {
        if (tok() != Token.NUM) {
            error("Se esperaba NUM al inicio de Expr");
        }
        String s = lexema();
        match(Token.NUM);
        if (tok() == Token.MAS) return S(s);
        if (tok() == Token.MENOS) return T(s);
        return s;
    }

    private String S(String soFar) {
        if (tok() != Token.MAS) return soFar; // λ
        match(Token.MAS);
        if (tok() != Token.NUM) error("Se esperaba NUM después de '+'");
        String num = lexema();
        match(Token.NUM);
        String newSo = soFar + " + " + num;
        return T(newSo);
    }

    private String T(String soFar) {
        if (tok() != Token.MENOS) return soFar; // λ
        match(Token.MENOS);
        if (tok() != Token.NUM) error("Se esperaba NUM después de '-'");
        String num = lexema();
        match(Token.NUM);
        String newSo = soFar + " - " + num;
        return S(newSo);
    }
}

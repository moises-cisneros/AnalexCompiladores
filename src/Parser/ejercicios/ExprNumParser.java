package Parser.ejercicios;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

public class ExprNumParser extends AbstractParser {

    public ExprNumParser(Analex analex) {
        super(analex);
    }

    @Override
    public Object parse() {
        return Expr();
    }

    public int Expr () {
        int izq = atr();
        match(Token.NUM);
        return Resto(izq);
    }

    private int Resto (int izq) {
        if (tok() == Token.MAS) {
            match(Token.MAS);
            int der = Expr();
            return izq + der;
        } else if (tok() == Token.MENOS) {
            match(Token.MENOS);
            int der = Expr();
            return izq - der;
        } else {
            return izq;
        }
    }

    public String pretty(Object o) {
        return "Resultado: " + o;
    }
}

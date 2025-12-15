package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

public class ListaExprSumParser extends AbstractParser {

    public ListaExprSumParser(Analex analex) {
        super(analex);
    }

    @Override
    public Object parse() {
        int res = Lista();
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Entrada extra después de la expresión");
        }
        return res;
    }

    public int Lista() {
        match(Token.CA);
        int resp = masItem();
        match(Token.CC);
        return resp;
    }

    // Cinta = [5-[15 3] 20 [1-[6 4] [9] 5]]
    private int masItem() {
        if (tok() == Token.NUM || tok() == Token.CA || tok() == Token.MENOS) {
            return item() + masItem();
        } else {
            return 0;
        }
    }

    private int item() {
        if (tok() == Token.NUM) {
            int val = atr();
            match(Token.NUM);
            return val;
        } else if (tok() == Token.CA) {
            return Lista();
        } else if (tok() == Token.MENOS) {
            match(Token.MENOS);
            return -Lista();
        } else {
            error("Se esperaba NUM, '[' o '-' en ITEM");
            return 0;
        }
    }

    public String pretty(Object o) {
        return "Resultado: " + o;
    }
}

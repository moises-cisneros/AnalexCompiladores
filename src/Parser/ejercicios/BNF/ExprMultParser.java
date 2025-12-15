package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

/**
 * ExprMultParser
 * Grammar (implemented as syntactic+evaluation):
 * Expr -> Termino Aux    (allows leading - handled in Termino)
 * Termino -> [-] NUM * NUM
 * Aux -> + Expr | - Expr | λ
 *
 * The parser follows the user's pseudocode but implemented so Termino
 * handles optional unary minus before the first NUM.
 */
public class ExprMultParser extends AbstractParser {

    public ExprMultParser(Analex analex) {
        super(analex);
    }

    // Entry point
    @Override
    public Object parse() {
        int r = Expr();
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Se esperaba fin de entrada");
        }
        return Integer.valueOf(r);
    }

    // Expr -> Termino Aux
    public int Expr() {
        if (tok() == Token.NUM || tok() == Token.MENOS) {
            return Termino() + Aux();
        } else {
            error("Se esperaba NUM o '-' al inicio de Expr");
            return 0;
        }
    }

    // Termino -> NUM*NUM | -NUM*NUM
    public int Termino() {
        int signo = 1;
        if (tok() == Token.MENOS) {
            signo = -1;
            match(Token.MENOS);
        }

        if (tok() != Token.NUM) {
            error("Se esperaba NUM en Termino");
        }
        int izq = atr();
        match(Token.NUM);

        if (tok() != Token.POR) {
            error("Se esperaba '*'");
        }
        match(Token.POR);

        if (tok() != Token.NUM) {
            error("Se esperaba NUM en Termino (derecha)");
        }
        int der = atr();
        match(Token.NUM);

        return signo * izq * der;
    }

    // Aux -> Op Expr | λ
    public int Aux() {
        if (tok() == Token.MAS) {
            Op();
            return Expr();
        } else if (tok() == Token.MENOS) {
            Op();
            return -Expr();
        } else {
            return 0;
        }
    }

    // Op -> + | -
    public void Op() {
        if (tok() == Token.MAS) {
            match(Token.MAS);
        } else if (tok() == Token.MENOS) {
            match(Token.MENOS);
        } else {
            error("Se esperaba operador '+' o '-'");
        }
    }
}

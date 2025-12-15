package Parser.ejercicios.BNF;

import java.util.ArrayList;
import java.util.List;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

/**
 * Parser para la gramática:
 * S -> [ L ]
 * L -> ITEM R | λ
 * R -> , ITEM R | λ
 * ITEM -> NUM | ID
 *
 * Devuelve una List<Object> donde Object es Integer (NUM) o String (ID).
 */
public class ParserS extends AbstractParser {

    public ParserS(Analex analex) {
        super(analex);
    }

    @Override
    public Object parse() {
        List<Object> res = S();
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Se esperaba fin de entrada después de S");
        }
        return res;
    }

    // S -> [ L ]
    private List<Object> S() {
        match(Token.CA); // '['
        List<Object> contenido = L();
        match(Token.CC); // ']'
        return contenido == null ? new ArrayList<>() : contenido;
    }

    // L -> ITEM R | λ
    private List<Object> L() {
        if (tok() == Token.CC) {
            return new ArrayList<>(); // λ
        }
        List<Object> lista = new ArrayList<>();
        lista.add(ITEM());
        // R -> , ITEM R repeated -> handle with loop
        while (tok() == Token.COMA) {
            match(Token.COMA);
            lista.add(ITEM());
        }
        return lista;
    }

    // ITEM -> NUM | ID
    private Object ITEM() {
        int t = tok();
        if (t == Token.NUM) {
            int v = atr();
            match(Token.NUM);
            return Integer.valueOf(v);
        } else if (t == Token.ID) {
            String id = lexema();
            match(Token.ID);
            return id;
        } else {
            error("Se esperaba NUM o ID en ITEM, se encontró: '" + lexema() + "'");
            return null;
        }
    }

    // Pretty printer
    public static String pretty(Object o) {
        if (o == null) return "null";
        if (o instanceof Integer) return o.toString();
        if (o instanceof String) return o.toString();
        if (o instanceof List) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            List<?> L = (List<?>) o;
            for (int i = 0; i < L.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(pretty(L.get(i)));
            }
            sb.append("]");
            return sb.toString();
        }
        return o.toString();
    }
}

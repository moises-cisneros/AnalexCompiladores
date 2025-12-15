package Parser.ejercicios.BNF;

import java.util.ArrayList;
import java.util.List;

import Lexer.Token;
import Parser.AbstractParser;
import Lexer.Analex;

/**
 * Parser para la gramática:
 * Lista -> [ L ]
 * L -> Elem R | λ
 * R -> , Elem R | λ
 * Elem -> NUM | Lista
 *
 * Construye una estructura List<Object> donde Object es Integer o List (sublista).
 */
public class ParserListaBNF extends AbstractParser {

    public ParserListaBNF(Analex analex) {
        super(analex);
    }

    @Override
    public Object parse() {
        List<Object> res = lista();
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Se esperaba fin de entrada después de la lista");
        }
        return res;
    }

    // Lista -> [ L ]
    private List<Object> lista() {
        match(Token.CA); // '['
        List<Object> contenido = L();
        match(Token.CC); // ']'
        return contenido == null ? new ArrayList<>() : contenido;
    }

    // L -> Elem R | λ
    private List<Object> L() {
        int tok = tok();
        if (tok == Token.CC) {
            // λ
            return new ArrayList<>();
        }
        List<Object> lista = new ArrayList<>();
        lista.add(elem());
        // R handled as repeated comma
        while (tok() == Token.COMA) {
            match(Token.COMA);
            lista.add(elem());
        }
        return lista;
    }

    // Elem -> NUM | Lista
    private Object elem() {
        int tok = tok();
        if (tok == Token.NUM) {
            int v = atr();
            match(Token.NUM);
            return Integer.valueOf(v);
        } else if (tok == Token.CA) {
            return lista();
        } else {
            error("Se esperaba NUM o '[' en Elem, se encontró: '" + analex.lexema() + "'");
            return null;
        }
    }

    // Pretty-print de la estructura
    public static String pretty(Object o) {
        if (o == null) return "null";
        if (o instanceof Integer) return o.toString();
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

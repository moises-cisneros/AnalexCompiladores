package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Cinta;

public class TestParserS {
    public static void main(String[] args) {
        String[] casos = {
            "[]",
            "[23]",
            "[Z]",
            "[23,w,y,15,20]",
            "[23, w, y, 15, 20]" // con espacios
            ,"[ , ]" // error: elemento vacío
            ,"[23, ,15]" // error: elemento vacío
        };

        for (String c : casos) {
            try {
                Cinta cinta = new Cinta(c);
                Analex analex = new Analex(cinta);
                ParserS parser = new ParserS(analex);
                Object res = parser.parse();
                System.out.println("Entrada: " + c + " => " + ParserS.pretty(res));
            } catch (Exception e) {
                System.out.println("Entrada: " + c + " => ERROR: " + e.getMessage());
            }
        }
    }
}

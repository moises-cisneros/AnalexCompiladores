package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Cinta;

public class TestParserListaBNF {
    public static void main(String[] args) {
        String[] casos = {
            "[]",
            "[23]",
            "[18,15,60]",
            "[8,[20,5],60,[],34]",
            "[8,[35,5,[6],12,[],3],37,[20],17]",
            "[8, [20, 5], 60, [], 34]" // con espacios
            ,"[8, ,60]" // error: elemento vacío
            ,"[8,[20,5],60,[,34]]" // error: elemento vacío
        };

        for (String c : casos) {
            try {
                Cinta cinta = new Cinta(c);
                Analex analex = new Analex(cinta);
                ParserListaBNF parser = new ParserListaBNF(analex);
                Object res = parser.parse();
                System.out.println("Entrada: " + c + " => " + ParserListaBNF.pretty(res));
            } catch (Exception e) {
                System.out.println("Entrada: " + c + " => ERROR: " + e.getMessage());
            }
        }
    }
}

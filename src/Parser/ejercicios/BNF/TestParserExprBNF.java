package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Cinta;

public class TestParserExprBNF {
    public static void main(String[] args) {
        String[] casos = {
            "235",
            "23+16",
            "23-15",
            "16+15-12",
            "11-15+12-4+60",
            "23 + 16",
            "16 + 15 - 12",
            "invalid",
            "23+",
            "23-+15"
        };

        for (String c: casos) {
            try {
                Cinta cinta = new Cinta(c);
                Analex analex = new Analex(cinta);
                ParserExprBNF p = new ParserExprBNF(analex);
                String normalized = (String) p.parse();
                System.out.println("Entrada: " + c + " => ACEPTADA: " + normalized);
            } catch (Exception e) {
                System.out.println("Entrada: " + c + " => RECHAZADA: " + e.getMessage());
            }
        }
    }
}

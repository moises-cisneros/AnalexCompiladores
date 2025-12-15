package Parser.ejercicios;

import Lexer.Analex;
import Lexer.Cinta;

public class TextExprNumParser {

    public static void main(String[] args) {
        String[] casos = {
            "235",
            "23+16",
            "23-15",
            "16+15-12",
            "11-15+12-4+60",
            "23 + 16",
            "16 + 15 - 12",
            "12 - 4 + 8",
            "40 + 20 - 10 - 50 + 6",
            "invalid",
            "23+",
            "23-+15"
        };

        for (String c: casos) {
            try {
                Cinta cinta = new Cinta(c);
                Analex analex = new Analex(cinta);
                ExprNumParser parser = new ExprNumParser(analex);
                System.out.println("Entrada: " + c + " => SUMADA: " + parser.Expr());
            } catch (Exception e) {
                System.out.println("Entrada: " + c + " => RECHAZADA: " + e.getMessage());
            }
        }
    }

}

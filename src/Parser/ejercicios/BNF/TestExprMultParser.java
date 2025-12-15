package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Cinta;

public class TestExprMultParser {
    public static void main(String[] args) {
        String[] casos = {
            "-23*1 + 12*2 - -10*20",
            "23*2",
            "-5*3",
            "10*2 + -3*4",
            "invalid",
            "23*" // invalid
        };

        for (String c: casos) {
            try {
                Cinta cinta = new Cinta(c);
                Analex analex = new Analex(cinta);
                ExprMultParser p = new ExprMultParser(analex);
                int res = (int) p.parse();
                System.out.println("Entrada: '" + c + "' => ACEPTADA: " + res);
            } catch (Exception e) {
                System.out.println("Entrada: '" + c + "' => RECHAZADA: " + e.getMessage());
            }
        }
    }
}

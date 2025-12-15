package Parser.ejercicios.BNF;

import Lexer.Analex;
import Lexer.Cinta;

public class TestListaExprSumParser {
    public static void main(String[] args) {
        String[] casos = {
                "[]",
                "[10 8 3]",
                "[20 [18 3] 4]",
                "[10-[3 17] 40]",
                "[5-[15 3] 20 [1-[6 4] [9] 5]]",
                "[  23 + 16 ,15 - 10,5 + 5 ]", // con espacios
                "[23+16, invalid, 5+5]", // error en un elemento
                "[23+16, 15-10, 5+]" // error en un elemento
        };

        for (String c : casos) {
            try {
                Cinta cinta = new Cinta(c);
                Analex analex = new Analex(cinta);
                ListaExprSumParser parser = new ListaExprSumParser(analex);
                int res = (int) parser.parse();
                System.out.println("Entrada: " + c + " => " + res);
            } catch (Exception e) {
                System.out.println("Entrada: " + c + " => ERROR: " + e.getMessage());
            }
        }
    }
}

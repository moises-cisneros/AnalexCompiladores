package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Token;

/**
 * EJERCICIO 2: Parser para Ladder (números consecutivos)
 * 
 * BNF ORIGINAL (Recursión izquierda):
 * Ladder → Ladder, NUM | NUM
 * 
 * BNF TRANSFORMADA A LL1 (Recursión derecha):
 * Ladder → NUM masNum
 * masNum → , NUM masNum | λ
 * 
 * OBJETIVO: Verificar que los números sean consecutivos
 * 
 * Ejemplos:
 * 54 → Ok
 * 2, 3 → Ok
 * 5, 4 → Error
 * 8, 9, 10, 11 → Ok
 * 10, 11, 15, 12, 13 → Error
 */
public class Ejercicio2_Ladder {
    private Analex analex;
    
    public Ejercicio2_Ladder(Analex analex) {
        this.analex = analex;
    }
    
    public void parse() {
        ladder();
        
        // Verificar fin de entrada
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Se esperaba fin de entrada");
        }
    }
    
    /**
     * Ladder → NUM masNum
     */
    private void ladder() {
        if (analex.Preanalisis().getNom() != Token.NUM) {
            error("Se esperaba un número");
        }

        int numAnterior = analex.Preanalisis().getAtr();
        match(Token.NUM);

        masNum(numAnterior);
    }

    /**
     * masNum → , NUM masNum | λ
     * 
     * @param numAnterior El número anterior en la secuencia
     */
    private void masNum(int numAnterior) {
        int tok = analex.Preanalisis().getNom();

        if (tok == Token.COMA) {
            match(Token.COMA);

            if (analex.Preanalisis().getNom() != Token.NUM) {
                error("Se esperaba un número después de la coma");
            }

            int numActual = analex.Preanalisis().getAtr();
            match(Token.NUM);

            // Verificar que sea consecutivo
            if (numActual != numAnterior + 1) {
                System.out.println("Error: " + numActual +
                        " no es consecutivo de " + numAnterior);
            }

            // Continuar con el resto
            masNum(numActual);
        }
        // Caso λ: no hacer nada, termina la secuencia
    }
    
    /**
     * Match - Verifica y consume el token esperado
     */
    private void match(int tokenEsperado) {
        if (analex.Preanalisis().getNom() == tokenEsperado) {
            analex.avanzar();
        } else {
            error("Se esperaba token " + tokenEsperado + 
                  " pero se encontró " + analex.Preanalisis().getNom());
        }
    }
    
    /**
     * Reporta un error de sintaxis
     */
    private void error(String mensaje) {
        throw new RuntimeException("Error de parsing: " + mensaje);
    }
}

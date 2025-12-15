package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Token;

/**
 * EJERCICIO 3: Parser para Lista PROLOG con suma de pares
 * 
 * BNF:
 * Lista → [masItem]
 * masItem → NUM masItem | - NUM masItem | λ
 * 
 * OBJETIVO: Devolver la suma de los números pares
 * 
 * Ejemplos:
 * [] = 0
 * [33 -20 2 11] = -18  // -20+2 = -18
 * [11 -81 -39] = 0     // Todos impares
 */
public class Ejercicio3_ListaPares {
    private Analex analex;
    
    public Ejercicio3_ListaPares(Analex analex) {
        this.analex = analex;
    }
    
    public int parse() {
        int resultado = lista();
        
        // Verificar fin de entrada
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Se esperaba fin de entrada");
        }
        
        return resultado;
    }
    
    /**
     * Lista → [masItem]
     */
    private int lista() {
        match(Token.CA);  // Consumir '['
        int suma = masItem();
        match(Token.CC);  // Consumir ']'
        return suma;
    }
    
    /**
     * masItem → NUM masItem | - NUM masItem | λ
     */
    private int masItem() {
        int tok = analex.Preanalisis().getNom();
        
        if (tok == Token.CC) {
            // Caso λ: lista vacía o fin
            return 0;
        } else if (tok == Token.NUM) {
            // Caso: NUM masItem
            int num = analex.Preanalisis().getAtr();
            match(Token.NUM);
            
            int suma = masItem();
            
            // Sumar solo si es par
            if (esPar(num)) {
                suma += num;
            }
            
            return suma;
            
        } else if (tok == Token.MENOS) {
            // Caso: - NUM masItem
            match(Token.MENOS);
            
            if (analex.Preanalisis().getNom() != Token.NUM) {
                error("Se esperaba un número después de '-'");
            }
            
            int num = analex.Preanalisis().getAtr();
            match(Token.NUM);
            
            int suma = masItem();
            
            // Sumar como negativo solo si es par
            if (esPar(num)) {
                suma -= num;  // Restar porque es negativo
            }
            
            return suma;
            
        } else {
            error("Token inesperado: " + tok);
            return 0;
        }
    }
    
    /**
     * Verifica si un número es par
     */
    private boolean esPar(int num) {
        return num % 2 == 0;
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

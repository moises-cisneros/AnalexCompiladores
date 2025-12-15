package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

/**
 * EJERCICIO 1: Parser para Lista de PROLOG con suma alternada
 * 
 * BNF:
 * Lista -> [masItem]
 * masItem -> item masItem | λ
 * item -> NUM | Lista
 * 
 * OBJETIVO: Calcular valor alternando operaciones -,+,-,+...
 * 
 * Ejemplos:
 * [] = 0
 * [10 8 3 9] = 10-8-3-9 = -4
 * [20 [6 3 9] 4] = 20-(6-3+9)+4 = 12
 */
public class Ejercicio1_ListaProlog extends AbstractParser {
    
    public Ejercicio1_ListaProlog(Analex analex) {
        super(analex);
    }
    
    @Override
    public Object parse() {
        return lista();
    }
    
    /**
     * Lista -> [masItem]
     */
    private int lista() {
        match(Token.CA);  // Consumir '['
        int resultado = masItem(true);  // true indica que empezamos con resta
        match(Token.CC);  // Consumir ']'
        return resultado;
    }
    
    /**
     * masItem -> item masItem | λ
     * @param usarResta true si el siguiente item se resta, false si se suma
     */
    private int masItem(boolean usarResta) {
        // TODO: Implementar según la BNF
        // Pista: Verificar si hay item (NUM o '[') o es λ (cuando viene ']')
        
        if (tok() == Token.CC) {
            // Caso λ: lista vacía o fin de items
            return 0;
        }
        
        // Caso: item masItem
        int valorItem = item();
        
        if (usarResta) {
            return valorItem - masItem(false);  // Próximo item se suma
        } else {
            return valorItem + masItem(true);   // Próximo item se resta
        }
    }
    
    /**
     * item -> NUM | Lista
     */
    private int item() {
        // TODO: Implementar según la BNF
        // Pista: Verificar si es NUM o '['
        
        if (tok() == Token.NUM) {
            int valor = atr();  // Obtener el valor del número
            match(Token.NUM);
            return valor;
        } else if (tok() == Token.CA) {
            // Es una sublista
            return lista();
        } else {
            error("Se esperaba NUM o '[' pero se encontró: " + tok());
            return 0;  // No se alcanza
        }
    }
}

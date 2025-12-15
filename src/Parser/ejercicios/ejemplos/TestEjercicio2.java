package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Cinta;

/**
 * Clase Main para probar el Ejercicio 2: Ladder (números consecutivos)
 */
public class TestEjercicio2 {
    
    public static void main(String[] args) {
        // CASOS DE PRUEBA
        String[] casos = {
            "54",                // Ok
            "2,3",              // Ok
            "5,4",              // Error
            "8,9,10,11",        // Ok
            "10,11,15,12,13"    // Error
        };
        
        boolean[] deberiaFallar = {false, false, true, false, true};
        
        System.out.println("=== PRUEBAS EJERCICIO 2: Ladder (Consecutivos) ===\n");
        
        for (int i = 0; i < casos.length; i++) {
            String entrada = casos[i];
            
            System.out.println("Probando: " + entrada);
            
            try {
                // Crear el analizador léxico
                Cinta cinta = new Cinta(entrada);
                Analex analex = new Analex(cinta);
                
                // Crear el parser
                Ejercicio2_Ladder parser = new Ejercicio2_Ladder(analex);
                
                // Ejecutar el parsing
                parser.parse();
                
                if (!deberiaFallar[i]) {
                    System.out.println("✓ OK - Secuencia válida");
                } else {
                    System.out.println("(Se imprimió error de no consecutivo)");
                }
                
            } catch (Exception e) {
                System.out.println("✗ ERROR | " + e.getMessage());
            }
            System.out.println();
        }
    }
}

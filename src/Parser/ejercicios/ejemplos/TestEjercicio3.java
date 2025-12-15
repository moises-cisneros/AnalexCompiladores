package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Cinta;

/**
 * Clase Main para probar el Ejercicio 3: Lista con suma de pares
 */
public class TestEjercicio3 {
    
    public static void main(String[] args) {
        // CASOS DE PRUEBA
        String[] casos = {
            "[]",              // Esperado: 0
            "[33-20 2 11]",    // Esperado: -18  (-20+2)
            "[11-81-39]"       // Esperado: 0 (todos impares)
        };
        
        int[] esperados = {0, -18, 0};
        
        System.out.println("=== PRUEBAS EJERCICIO 3: Lista con suma de pares ===\n");
        
        for (int i = 0; i < casos.length; i++) {
            String entrada = casos[i];
            int esperado = esperados[i];
            
            try {
                // Crear el analizador léxico
                Cinta cinta = new Cinta(entrada);
                Analex analex = new Analex(cinta);
                
                // Crear el parser
                Ejercicio3_ListaPares parser = new Ejercicio3_ListaPares(analex);
                
                // Ejecutar el parsing
                int resultado = (int) parser.parse();
                
                // Verificar resultado
                String status = (resultado == esperado) ? "✓ OK" : "✗ FALLO";
                System.out.println(status + " | Entrada: " + entrada);
                System.out.println("       Resultado: " + resultado + 
                                 ", Esperado: " + esperado);
                
            } catch (Exception e) {
                System.out.println("✗ ERROR | Entrada: " + entrada);
                System.out.println("       " + e.getMessage());
            }
            System.out.println();
        }
    }
}

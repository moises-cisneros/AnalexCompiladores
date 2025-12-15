package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Cinta;

/**
 * Clase Main para probar el Ejercicio 1: Lista PROLOG con suma alternada
 * 
 * INSTRUCCIONES:
 * 1. Modifica la variable 'entrada' con tu caso de prueba
 * 2. Ejecuta esta clase como programa Java
 * 3. Verifica el resultado
 */
public class TestEjercicio1 {
    
    public static void main(String[] args) {
        // CASOS DE PRUEBA
        String[] casos = {
            "[]",                    // Esperado: 0
            "[10 8 3 9]",           // Esperado: -4  (10-8-3-9)
            "[20 [6 3 9] 4]",       // Esperado: 12  (20-(6-3+9)+4)
            "[10 5 [3 17] [40 1]]", // Esperado: -48
            "[5 [15 3 6] 20 [1 [6 4] [9] 5]]" // Esperado: 4
        };
        
        int[] esperados = {0, -4, 12, -48, 4};
        
        System.out.println("=== PRUEBAS EJERCICIO 1: Lista PROLOG ===\n");
        
        for (int i = 0; i < casos.length; i++) {
            String entrada = casos[i];
            int esperado = esperados[i];
            
            try {
                // Crear el analizador léxico
                Cinta cinta = new Cinta(entrada);
                Analex analex = new Analex(cinta);
                
                // Crear el parser
                Ejercicio1_ListaProlog parser = new Ejercicio1_ListaProlog(analex);
                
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

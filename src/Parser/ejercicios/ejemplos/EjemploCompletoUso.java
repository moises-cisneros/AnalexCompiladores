package Parser.ejercicios.ejemplos;

import Lexer.Analex;
import Lexer.Cinta;
import Lexer.Token;

/**
 * ═══════════════════════════════════════════════════════════════
 * EJEMPLO COMPLETO DE USO DEL PARSER
 * ═══════════════════════════════════════════════════════════════
 * 
 * Este archivo muestra cómo crear un parser desde cero siguiendo
 * las instrucciones del ingeniero.
 * 
 * PASOS:
 * 1. Crear la clase del parser (sin extends, sin abstract)
 * 2. Implementar métodos según la BNF
 * 3. Usar match() para consumir tokens
 * 4. Usar analex.Preanalisis() para comparaciones
 * 5. Usar analex.Preanalisis().getAtr() para obtener valores
 */

/**
 * EJEMPLO: Parser simple para expresiones entre paréntesis
 * 
 * BNF:
 * Expr -> (NUM)
 * 
 * Entrada válida: (42)
 * Resultado: 42
 */
class EjemploSimple {
    private Analex analex;
    
    public EjemploSimple(Analex analex) {
        this.analex = analex;
    }
    
    public int parse() {
        return expr();
    }
    
    // Expr -> (NUM)
    private int expr() {
        match(Token.PA);  // Consumir '('
        
        // Obtener el valor del NUM
        int valor = analex.Preanalisis().getAtr();
        match(Token.NUM);
        
        match(Token.PC);  // Consumir ')'
        
        return valor;
    }
    
    private void match(int tokenEsperado) {
        if (analex.Preanalisis().getNom() == tokenEsperado) {
            analex.avanzar();
        } else {
            throw new RuntimeException("Error: se esperaba token " + tokenEsperado);
        }
    }
}

/**
 * EJEMPLO: Parser con alternativas
 * 
 * BNF:
 * Item -> NUM | (Item)
 * 
 * Entrada válida: 42 o (42) o ((42))
 */
class EjemploAlternativas {
    private Analex analex;
    
    public EjemploAlternativas(Analex analex) {
        this.analex = analex;
    }
    
    public int parse() {
        return item();
    }
    
    // Item -> NUM | (Item)
    private int item() {
        // COMPARACIÓN: analex.Preanalisis().getNom() ∈ {NUM}
        if (analex.Preanalisis().getNom() == Token.NUM) {
            // Primera alternativa: NUM
            int valor = analex.Preanalisis().getAtr();
            match(Token.NUM);
            return valor;
            
        } else if (analex.Preanalisis().getNom() == Token.PA) {
            // Segunda alternativa: (Item)
            match(Token.PA);
            int valor = item();  // Recursión
            match(Token.PC);
            return valor;
            
        } else {
            throw new RuntimeException("Error: se esperaba NUM o '('");
        }
    }
    
    private void match(int tokenEsperado) {
        if (analex.Preanalisis().getNom() == tokenEsperado) {
            analex.avanzar();
        } else {
            throw new RuntimeException("Error: se esperaba token " + tokenEsperado);
        }
    }
}

/**
 * EJEMPLO: Parser con producción λ (épsilon)
 * 
 * BNF:
 * Lista -> [masNum]
 * masNum -> NUM masNum | λ
 * 
 * Entrada válida: [] o [10] o [10 20 30]
 * Resultado: suma de los números
 */
class EjemploEpsilon {
    private Analex analex;
    
    public EjemploEpsilon(Analex analex) {
        this.analex = analex;
    }
    
    public int parse() {
        return lista();
    }
    
    // Lista -> [masNum]
    private int lista() {
        match(Token.CA);  // Consumir '['
        int suma = masNum();
        match(Token.CC);  // Consumir ']'
        return suma;
    }
    
    // masNum -> NUM masNum | λ
    private int masNum() {
        // Verificar si es λ (cuando viene ']')
        if (analex.Preanalisis().getNom() == Token.CC) {
            // Caso λ: devolver 0
            return 0;
        }
        
        // Caso recursivo: NUM masNum
        int valor = analex.Preanalisis().getAtr();
        match(Token.NUM);
        return valor + masNum();  // Suma acumulativa
    }
    
    private void match(int tokenEsperado) {
        if (analex.Preanalisis().getNom() == tokenEsperado) {
            analex.avanzar();
        } else {
            throw new RuntimeException("Error: se esperaba token " + tokenEsperado);
        }
    }
}

/**
 * MAIN - Pruebas de los ejemplos
 */
public class EjemploCompletoUso {
    
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════");
        System.out.println("  EJEMPLOS DE USO DEL PARSER");
        System.out.println("════════════════════════════════════════\n");
        
        // ===== EJEMPLO 1: Simple =====
        System.out.println("▶ EJEMPLO 1: Expresión simple (NUM)");
        probarSimple("(42)");
        System.out.println();
        
        // ===== EJEMPLO 2: Alternativas =====
        System.out.println("▶ EJEMPLO 2: Con alternativas");
        probarAlternativas("42");
        probarAlternativas("(42)");
        probarAlternativas("((42))");
        System.out.println();
        
        // ===== EJEMPLO 3: Con λ =====
        System.out.println("▶ EJEMPLO 3: Lista con épsilon (λ)");
        probarEpsilon("[]");
        probarEpsilon("[10]");
        probarEpsilon("[10 20 30]");
        System.out.println();
        
        System.out.println("════════════════════════════════════════");
        System.out.println("  CONCEPTOS CLAVE:");
        System.out.println("════════════════════════════════════════");
        System.out.println("1. match(token) - Consumir token esperado");
        System.out.println("2. analex.Preanalisis().getNom() - Obtener tipo de token");
        System.out.println("3. analex.Preanalisis().getAtr() - Obtener valor del token");
        System.out.println("4. Comparar con == para verificar tokens");
        System.out.println("5. Un método por cada símbolo no terminal");
        System.out.println();
    }
    
    private static void probarSimple(String entrada) {
        try {
            Cinta cinta = new Cinta(entrada);
            Analex analex = new Analex(cinta);
            EjemploSimple parser = new EjemploSimple(analex);
            int resultado = parser.parse();
            System.out.println("  ✓ " + entrada + " = " + resultado);
        } catch (Exception e) {
            System.out.println("  ✗ " + entrada + " → " + e.getMessage());
        }
    }
    
    private static void probarAlternativas(String entrada) {
        try {
            Cinta cinta = new Cinta(entrada);
            Analex analex = new Analex(cinta);
            EjemploAlternativas parser = new EjemploAlternativas(analex);
            int resultado = parser.parse();
            System.out.println("  ✓ " + entrada + " = " + resultado);
        } catch (Exception e) {
            System.out.println("  ✗ " + entrada + " → " + e.getMessage());
        }
    }
    
    private static void probarEpsilon(String entrada) {
        try {
            Cinta cinta = new Cinta(entrada);
            Analex analex = new Analex(cinta);
            EjemploEpsilon parser = new EjemploEpsilon(analex);
            int resultado = parser.parse();
            System.out.println("  ✓ " + entrada + " = " + resultado);
        } catch (Exception e) {
            System.out.println("  ✗ " + entrada + " → " + e.getMessage());
        }
    }
}

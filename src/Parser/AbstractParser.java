package Parser;

import Lexer.Analex;
import Lexer.Token;

/**
 * Clase base abstracta para todos los parsers.
 * Proporciona métodos comunes para el análisis sintáctico.
 * <p>
 * INSTRUCCIONES DE USO:
 * 1. Extender esta clase en tu parser específico
 * 2. Implementar los métodos según la BNF del ejercicio
 * 3. Usar match() para consumir tokens esperados
 * 4. Usar error() para reportar errores sintácticos
 */
public abstract class AbstractParser {
    protected Analex analex;

    public AbstractParser(Analex analex) {
        this.analex = analex;
    }

    /**
     * Verifica que el token actual sea el esperado y avanza.
     * Si no coincide, lanza un error.
     */
    protected void match(int tokenEsperado) {
        if (analex.Preanalisis().getNom() == tokenEsperado) {
            analex.avanzar();
        } else {
            error("Se esperaba token " + tokenEsperado +
                    " pero se encontró " + analex.Preanalisis());
        }
    }

    protected void match(String lexemaEsperado) {
        if (analex.lexema().equals(lexemaEsperado)) {
            analex.avanzar();
        } else {
            error("Se esperaba lexema '" + lexemaEsperado +
                    "' pero se encontró '" + analex.lexema() + "'");
        }
    }

    /**
     * Obtiene el nombre del token actual (preanalisis).
     */
    protected int tok() {
        return analex.Preanalisis().getNom();
    }

    /**
     * Obtiene el atributo del token actual.
     */
    protected int atr() {
        return analex.Preanalisis().getAtr();
    }

    /**
     * Obtiene el lexema actual.
     */
    protected String lexema() {
        return analex.lexema();
    }

    /**
     * Lanza un error de parsing con el mensaje especificado.
     */
    protected void error(String mensaje) {
        throw new RuntimeException("Error de parsing: " + mensaje);
    }

    /**
     * Método abstracto que debe implementarse para iniciar el parsing.
     * Retorna el resultado del análisis (depende de cada ejercicio).
     */
    public abstract Object parse();
}

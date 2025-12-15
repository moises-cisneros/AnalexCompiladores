package Parser;

import Lexer.Analex;
import Lexer.Token;

/**
 * PLANTILLA PARA PARSER
 * 
 * Copia esta plantilla para crear tus propios parsers.
 * 
 * INSTRUCCIONES:
 * 1. Renombra esta clase al nombre de tu parser
 * 2. Implementa los métodos según tu BNF
 * 3. Un método por cada símbolo no terminal
 * 4. Usa match() para consumir tokens esperados
 * 
 * EJEMPLO DE USO EN MAIN:
 * 
 * Cinta cinta = new Cinta("[10 20 30]");
 * Analex analex = new Analex(cinta);
 * MiParser parser = new MiParser(analex);
 * int resultado = parser.parse();
 * 
 */
public class PlantillaParser {
    private Analex analex;

    // Constructor
    public PlantillaParser(Analex analex) {
        this.analex = analex;
    }

    /**
     * Método principal que inicia el parsing.
     * Llama al símbolo inicial de tu BNF.
     */
    public int parse() {
        int resultado = simboloInicial();

        // Verificar que se consumió toda la entrada
        if (analex.Preanalisis().getNom() != Token.FIN) {
            error("Se esperaba fin de entrada");
        }

        return resultado;
    }

    /**
     * Método para el símbolo inicial de tu BNF.
     * Renombra según tu gramática.
     * 
     * Ejemplo:
     * BNF: Lista -> [masItem]
     */
    private int simboloInicial() {
        match("["); // Recibe un token y verifica que sea el esperado
        // match(Token.CA); // Consumir '['
        int resultado = 0; // Aquí va tu lógica
        // match(Token.CC); // Consumir ']'
        match("]"); // Recibe un token y verifica que sea el esperado
        return resultado;
    }

    /**
     * MÉTODO MATCH - Consumir un token esperado.
     * 
     * Verifica que el token actual sea el esperado y avanza.
     * Si no coincide, lanza un error.
     * 
     * Ejemplo:
     * match(Token.CA); // Espera '['
     * match(Token.NUM); // Espera un número
     */
    /*
     * private void match(int tokenEsperado) {
     * if (analex.Preanalisis().getNom() == tokenEsperado) {
     * analex.avanzar();
     * } else {
     * error("Se esperaba token " + nombreToken(tokenEsperado) +
     * " pero se encontró " + nombreToken(analex.Preanalisis().getNom()));
     * }
     * }
     */

    /**
     * MÉTODO MATCH - Consumir un token esperado por lexema.
     * 
     * Verifica que el lexema actual sea el esperado y avanza.
     * Si no coincide, lanza un error.
     * 
     * Ejemplo:
     * match("["); // Espera '['
     * match("10"); // Espera el lexema '10'
     * 
     */
    private void match(String esperado) {
        String actual = analex.lexema();
        if (actual.equals(esperado)) {
            analex.avanzar();
        } else {
            error("Se esperaba token '" + esperado +
                    "' pero se encontró '" + actual + "'");
        }
    }

    /**
     * OBTENER ATRIBUTO DEL TOKEN ACTUAL
     * 
     * Para NUM: devuelve el valor numérico
     * Para OPREL: devuelve el tipo de operador (IGUAL, MEN, MAY, etc.)
     * 
     * Ejemplo:
     * int valor = analex.Preanalisis().getAtr();
     * match(Token.NUM);
     */

    /**
     * VERIFICAR TIPO DE TOKEN
     * 
     * Ejemplo:
     * if (analex.Preanalisis().getNom() == Token.NUM) {
     * // Es un número
     * }
     * 
     * Verificar si está en un conjunto (como en papel: ∈ {NUM, ID}):
     * int tok = analex.Preanalisis().getNom();
     * if (tok == Token.NUM || tok == Token.ID) {
     * // Está en el conjunto {NUM, ID}
     * }
     */

    /**
     * Reporta un error de sintaxis.
     */
    private void error(String mensaje) {
        throw new RuntimeException("Error de parsing: " + mensaje +
                " en posición " + analex.lexema());
    }

    /**
     * Convierte un código de token a su nombre legible.
     */
    private String nombreToken(int token) {
        switch (token) {
            case Token.FIN:
                return "FIN";
            case Token.ERROR:
                return "ERROR";
            case Token.NUM:
                return "NUM";
            case Token.ID:
                return "ID";
            case Token.CA:
                return "'['";
            case Token.CC:
                return "']'";
            case Token.PA:
                return "'('";
            case Token.PC:
                return "')'";
            case Token.LA:
                return "'{'";
            case Token.LC:
                return "'}'";
            case Token.COMA:
                return "','";
            case Token.PTOCOMA:
                return "';'";
            case Token.MAS:
                return "'+'";
            case Token.MENOS:
                return "'-'";
            case Token.POR:
                return "'*'";
            case Token.DIV:
                return "'/'";
            default:
                return "Token(" + token + ")";
        }
    }
}

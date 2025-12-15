package Lexer;

public class Analex {
    private Cinta M;
    private Token R;
    private String ac;
    private int pos; // Posición de inicio del lexema del preanalisis(), calculado en el dt().
                     // Use Cinta.getPos() o sea pos=M.getPos();

    public Analex(Cinta c) {
        M = c;
        R = new Token();
        init();
    }

    public final void init() { // Rewind
        M.init();
        avanzar(); // Calcular el primer preanalisis.
    }

    public Token Preanalisis() {
        return R;
    }

    public String lexema() {
        return ac;
    }

    public void avanzar() {
        dt();
    }

    private void dt() {
        int estado = 0;
        ac = "";
        int nomToken = 0;

        pos = M.getPos();

        while (true) {
            char c = M.cc();
            switch (estado) {
                case 0:
                    if (espacio(c)) {
                        M.avanzar();
                        estado = 0;
                        pos = M.getPos();
                    } else if (c == Cinta.EOF)
                        estado = 200;
                    else if (digito(c)) {
                        // Reconocer números
                        ac = "" + c;
                        M.avanzar();
                        estado = 10;
                    } else if (letra(c)) {
                        // Reconocer identificadores/palabras reservadas
                        ac = "" + c;
                        M.avanzar();
                        estado = 20;
                    } else {
                        // Reconocer símbolos
                        ac = "" + c;
                        nomToken = Token.getNomToken(c);

                        if (nomToken >= 0) {
                            M.avanzar();
                            estado = 100;
                        } else // otro
                            estado = 300;
                    }
                    break;

                case 10: // Reconociendo NUM
                    if (digito(M.cc())) {
                        ac += M.cc();
                        M.avanzar();
                        estado = 10;
                    } else {
                        // Fin del número
                        R.setNom(Token.NUM);
                        R.setAtr(Integer.parseInt(ac));
                        return;
                    }
                    break;

                case 20: // Reconociendo ID o palabra reservada
                    if (letra(M.cc()) || digito(M.cc())) {
                        ac += M.cc();
                        M.avanzar();
                        estado = 20;
                    } else {
                        // Fin del identificador
                        // Verificar si es palabra reservada
                        int palabraReservada = esPalabraReservada(ac);
                        if (palabraReservada >= 0) {
                            R.setNom(palabraReservada);
                        } else {
                            R.setNom(Token.ID);
                            // El atributo del ID podría ser un índice en tabla de símbolos
                        }
                        return;
                    }
                    break;

                case 100:
                    R.setNom(nomToken);
                    return;

                case 200: // Estado final
                    R.setNom(Token.FIN);
                    return;

                case 300: // Estado final
                    R.setNom(Token.ERROR);
                    return;
            }
        }
    }

    private int esPalabraReservada(String lexema) {
        // Convertir a mayúsculas para comparación case-insensitive
        String lex = lexema.toUpperCase();
        
        switch (lex) {
            case "VAR": return Token.VAR;
            case "ARRAY": return Token.ARRAY;
            case "VOID": return Token.VOID;
            case "IF": return Token.IF;
            case "ELSE": return Token.ELSE;
            case "TO": return Token.TO;
            case "DO": return Token.DO;
            case "WHILE": return Token.WHILE;
            case "READLN": return Token.READLN;
            case "PRINTLN": return Token.PRINTLN;
            case "UNTIL": return Token.UNTIL;
            case "FALSE": return Token.FALSE;
            case "TRUE": return Token.TRUE;
            case "RETURN": return Token.RETURN;
            case "MAIN": return Token.MAIN;
            case "MOD": return Token.MOD;
            case "DIV": return Token.DIV;
            case "NOT": return Token.NOT;
            case "AND": return Token.AND;
            case "OR": return Token.OR;
            default: return -1; // No es palabra reservada
        }
    }

    public void resaltar() { // Para resaltar el lexema del Preanalisis en el progFuente.
        comunicate(pos, lexema());
    }

    public void comunicate(int pos, String lexema) { // Overridable. Para la Interfaz.

    }

    // ------------------------------------------------------------------------------
    private boolean espacio(char cc) {
        final int SPACE = 32, TAB = 9;
        return (cc == Cinta.EOLN || cc == SPACE || cc == TAB);
    }

    private boolean digito(char cc) {
        return ('0' <= cc && cc <= '9');
    }

    private boolean letra(char cc) {
        cc = Character.toUpperCase(cc); // Convertir a mayúsculas.
        return ('A' <= cc && cc <= 'Z');
    }
}

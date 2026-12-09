# Guía Técnica de Parsers

Esta guía explica cómo implementar nuevos parsers descendentes recursivos sobre el analizador léxico del proyecto (`src/Lexer/`).

> **Estado del Lexer:** `Analex.java` ya reconoce números (`Token.NUM` con su valor en `atr`), identificadores (`Token.ID`), cadenas (`Token.STRINGctte`), operadores, símbolos y palabras reservadas definidas en `Token.java`.

---

## 1. Enfoques disponibles

Puedes crear un parser nuevo de dos maneras:

1. **Extendiendo `AbstractParser` (recomendado):** provee `match(int)`, `match(String)`, `tok()`, `atr()`, `lexema()` y `error(String)` para mantener el código limpio.
2. **Copiando `PlantillaParser.java`:** clase independiente sin herencia que accede directamente a `analex.Preanalisis()`. Útil si prefieres no usar `extends AbstractParser`.

### Métodos de `AbstractParser`

| Método | Descripción | Ejemplo |
|---|---|---|
| `match(int token)` | Verifica el token actual y avanza | `match(Token.NUM)` |
| `match(String lexema)` | Verifica el lexema actual y avanza | `match("[")` |
| `tok()` | Retorna el nombre del token actual | `if (tok() == Token.CA)` |
| `atr()` | Retorna el atributo del token actual | `int valor = atr();` |
| `lexema()` | Retorna el lexema del token actual | `String lex = lexema();` |
| `error(String msg)` | Lanza `RuntimeException` con el mensaje | `error("Token inesperado")` |
| `parse()` | Método abstracto de entrada al parser | `@Override public Object parse()` |

---

## 2. Flujo de trabajo para un ejercicio

### Paso 1: Analizar la BNF

1. Identifica terminales y no terminales.
2. Si la gramática tiene **recursión izquierda**, transfórmala a LL(1):

```text
BNF original (recursión izquierda):
Ladder → Ladder , NUM | NUM

BNF transformada (LL(1)):
Ladder → NUM masNum
masNum → , NUM masNum | λ
```

### Paso 2: Crear la clase del parser

Crea tu clase dentro de `src/Parser/ejercicios/`:

```java
package Parser.ejercicios;

import Lexer.Analex;
import Lexer.Token;
import Parser.AbstractParser;

public class MiEjercicioParser extends AbstractParser {

    public MiEjercicioParser(Analex analex) {
        super(analex);
    }

    @Override
    public Object parse() {
        Object resultado = simboloInicial();
        if (tok() != Token.FIN) {
            error("Se esperaba fin de entrada");
        }
        return resultado;
    }

    private Object simboloInicial() {
        // Un método por cada símbolo no terminal de la BNF
        return null;
    }
}
```

### Paso 3: Traducir producciones BNF a métodos

**Alternativas (`A → B | C`):**

```java
// BNF: item → NUM | Lista
private int item() {
    if (tok() == Token.NUM) {
        int valor = atr();
        match(Token.NUM);
        return valor;
    } else if (tok() == Token.CA) { // '['
        return lista();
    } else {
        error("Token inesperado");
        return 0;
    }
}
```

**Producciones con λ (épsilon):**

```java
// BNF: masItem → item masItem | λ
private int masItem() {
    if (tok() == Token.CC) { // ']' indica fin de la lista
        return 0;
    }
    int val = item();
    return val + masItem();
}
```

**Secuencias (`Lista → [ masItem ]`):**

```java
private int lista() {
    match(Token.CA);
    int resultado = masItem();
    match(Token.CC);
    return resultado;
}
```

### Paso 4: Probar el parser

```java
package Parser.ejercicios;

import Lexer.Analex;
import Lexer.Cinta;

public class TestMiEjercicio {
    public static void main(String[] args) {
        Cinta cinta = new Cinta("[10 8 3]");
        Analex analex = new Analex(cinta);
        MiEjercicioParser parser = new MiEjercicioParser(analex);

        try {
            Object resultado = parser.parse();
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

Compilación y ejecución desde la raíz del repositorio:

```powershell
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\MiEjercicioParser.java src\Parser\ejercicios\TestMiEjercicio.java
java -cp build\classes Parser.ejercicios.TestMiEjercicio
```

---

## 3. Tokens disponibles (`src/Lexer/Token.java`)

- **Símbolos:** `CA` (`[`), `CC` (`]`), `PA` (`(`), `PC` (`)`), `LA` (`{`), `LC` (`}`), `COMA` (`,`), `PTOCOMA` (`;`), `DOTS` (`..`), `DOSPUNTOS` (`:`), `ASSIGN` (`:=`, `=`)
- **Operadores:** `MAS` (`+`), `MENOS` (`-`), `POR` (`*`), `DIV` (`/` o `div`), `MOD` (`%` o `mod`), `NOT` (`!` o `not`), `AND` (`and`), `OR` (`or`), `OPREL` (`==`, `<`, `>`, `<=`, `>=`, `!=`, `<>`)
- **Valores y tipos:** `NUM`, `ID`, `STRINGctte`, `TIPO` (`CHAR`, `BOOLEAN`, `INTEGER`)
- **Palabras reservadas:** `VAR`, `ARRAY`, `VOID`, `IF`, `ELSE`, `TO`, `DO`, `WHILE`, `READLN`, `PRINTLN`, `UNTIL`, `FALSE`, `TRUE`, `RETURN`, `MAIN`
- **Control:** `FIN`, `ERROR`

---

## 4. Buenas prácticas

- Crea una clase por ejercicio dentro de `src/Parser/ejercicios/`.
- No modifiques las clases de `src/Lexer/` salvo que necesites agregar un token nuevo.
- Nombra cada método igual que su símbolo no terminal en la BNF.
- Prueba siempre casos válidos e inválidos, incluyendo entradas vacías o con tokens sobrantes antes de `Token.FIN`.

---

## 5. Solución de problemas

- **"Se esperaba token X pero se encontró Y":** verifica que el orden de los `match()` coincida con la BNF y que no falte consumir algún delimitador.
- **`StackOverflowError`:** revisa si quedó recursión izquierda sin transformar o si falta el caso base (`λ`) en una producción recursiva.
- **El parser acepta prefijos inválidos:** asegúrate de comprobar `tok() == Token.FIN` al terminar el símbolo inicial en `parse()`.

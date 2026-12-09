# AnalexCompiladores

Analizador léxico y colección de parsers descendentes recursivos (LL(1)) en Java 21 para ejercicios de Compiladores.

## Requisitos

- **Java 21 (JDK 21)** — configurado en `nbproject/project.properties` (`javac.source=21`, `javac.target=21`).

## Estructura del proyecto

```text
src/
├── Lexer/                          # Analizador léxico (Cinta, Analex, Token, Main)
├── UI/                             # Interfaz gráfica (Interfaz.java)
└── Parser/                         # Parsers y ejercicios
    ├── AbstractParser.java         # Clase base con helpers (match, tok, atr, lexema, error)
    ├── PlantillaParser.java        # Plantilla independiente (sin herencia)
    └── ejercicios/
        ├── ExprNumParser.java
        ├── LadderParser.java
        ├── TextExprNumParser.java
        ├── ejemplos/               # Ejemplos resueltos y sus tests
        │   ├── EjemploCompletoUso.java
        │   ├── Ejercicio1_ListaProlog.java
        │   ├── Ejercicio2_Ladder.java
        │   ├── Ejercicio3_ListaPares.java
        │   ├── TestEjercicio1.java
        │   ├── TestEjercicio2.java
        │   └── TestEjercicio3.java
        └── BNF/                    # Parsers y tests basados en BNF
            ├── ExprMultParser.java
            ├── ListaExprSumParser.java
            ├── ParserExprBNF.java
            ├── ParserListaBNF.java
            ├── ParserS.java
            └── Test*.java
```

## Inicio rápido

Desde la raíz del repositorio:

```powershell
# Compilar los ejemplos
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\ejemplos\*.java

# Ejecutar un test de ejemplo
java -cp build\classes Parser.ejercicios.ejemplos.TestEjercicio1
```

Para compilar los ejercicios BNF:

```powershell
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\BNF\*.java
java -cp build\classes Parser.ejercicios.BNF.TestParserS
```

## Documentación

Consulta [doc/PARSER.md](doc/PARSER.md) para la guía completa de implementación:

- Flujo paso a paso (análisis de BNF y transformación LL(1))
- Uso de `AbstractParser` vs. `PlantillaParser`
- Tabla de tokens de `Token.java`
- Solución de problemas frecuentes

## Ejemplos de entrada (`doc/examples/`)

- [programa_ejemplo.txt](doc/examples/programa_ejemplo.txt): programa completo en el lenguaje fuente del proyecto (variables globales, arreglos, funciones `void`, `Main`, estructuras de control y comentarios) para probar el analizador léxico.
- [todos_los_tokens.txt](doc/examples/todos_los_tokens.txt): batería rápida con todos los tokens reconocidos por `Analex` (palabras reservadas, símbolos, operadores, números, identificadores, cadenas y tipos).
- [nombres_tokens.txt](doc/examples/nombres_tokens.txt): listado ordenado de los nombres de constantes de `Token.java` (`FIN`, `ERROR`, `VAR`, ..., `TIPO`).

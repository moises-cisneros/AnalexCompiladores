# Guía de Contribución

Gracias por contribuir a **AnalexCompiladores**.

## Requisitos

- **Java 21 (JDK 21)**

## Cómo contribuir

1. Crea una rama descriptiva desde `main` (por ejemplo: `feat/nuevo-ejercicio` o `fix/lexer-token`).
2. Coloca los nuevos parsers y sus clases de prueba dentro de `src/Parser/ejercicios/`.
3. Sigue las convenciones técnicas descritas en [doc/PARSER.md](doc/PARSER.md) (extender `AbstractParser`, un método por símbolo no terminal y verificación de `Token.FIN`).
4. Evita modificar `src/Lexer/` o `src/UI/` a menos que el cambio requiera nuevos tokens o ajustes en el analizador léxico.
5. Verifica que tu código compile y pase sus pruebas con Java 21 antes de hacer commit:

```powershell
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\TuEjercicio.java src\Parser\ejercicios\TestTuEjercicio.java
java -cp build\classes Parser.ejercicios.TestTuEjercicio
```

## Convención de commits

Usa **Conventional Commits**:

- `feat:` nueva funcionalidad o ejercicio
- `fix:` corrección de errores en lexer o parsers
- `docs:` cambios en documentación
- `chore:` tareas de mantenimiento o configuración

## Pull Requests

- Incluye una descripción breve del cambio y cómo probarlo.
- Asegúrate de no incluir archivos generados ni de IDE (`build/`, `out/`, `.idea/`, `*.class`), ya cubiertos por `.gitignore`.

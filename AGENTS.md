# AGENTS.md

Guía de contexto y reglas para agentes de IA que trabajen en este repositorio.

## Indexación y exploración con CodeGraph

Si eres un agente de IA, utiliza **CodeGraph** para indexar y explorar la estructura del proyecto antes de realizar búsquedas amplias de archivos o lecturas completas:

- Ejecuta `gentle-ai codegraph init` si el directorio `.codegraph/` no existe en la raíz del proyecto.
- Usa `codegraph_explore` para consultar definiciones de clases, métodos, árboles de llamadas e impacto de cambios en `src/`.
- Para búsquedas exactas de texto en documentación (`.md`), archivos de configuración o logs, utiliza `rg` (ripgrep).

## Reglas del proyecto

- **Lenguaje y versión:** Java 21 (`javac.source=21`, `javac.target=21` en `nbproject/project.properties`).
- **Módulos protegidos:** no modifiques `src/Lexer/` ni `src/UI/` salvo que la tarea requiera explícitamente agregar nuevos tokens o cambiar la interfaz.
- **Área de trabajo:** los nuevos parsers y pruebas deben ubicarse en `src/Parser/ejercicios/`, preferiblemente extendiendo `Parser.AbstractParser`.
- **Cero atribución de IA en commits:** queda estrictamente prohibido incluir `Co-Authored-By`, firmas, notas o cualquier mención a herramientas, modelos o asistentes de IA en mensajes de commit, descripciones de PR o comentarios de código. Usa únicamente **Conventional Commits**.
- **Hooks de Git:** el repositorio incluye hooks en `.githooks/` (`git config core.hooksPath .githooks`) para validar mensajes de commit, compilación y ausencia de atribución de IA antes de hacer commit o push.
- **Documentación existente:**
  - [README.md](README.md): visión general, estructura y comandos rápidos.
  - [doc/PARSER.md](doc/PARSER.md): guía técnica para traducir gramáticas BNF/LL(1) a parsers en Java.
  - [CONTRIBUTING.md](CONTRIBUTING.md): flujo de contribución y convenciones de commits.

## Compilación y verificación

Compila y ejecuta las pruebas relevantes antes de dar por terminada cualquier modificación:

```powershell
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\ejemplos\*.java
java -cp build\classes Parser.ejercicios.ejemplos.TestEjercicio1
```

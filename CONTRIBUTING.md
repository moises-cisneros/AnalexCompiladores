# Guía de Contribución

Gracias por contribuir a **AnalexCompiladores**. Esta guía resume el flujo de trabajo, las convenciones de commits y las verificaciones automáticas del repositorio.

## Requisitos y configuración inicial

- **Java 21 (JDK 21)**
- **Git**

Activa los hooks del repositorio una sola vez después de clonar:

```powershell
git config core.hooksPath .githooks
```

Los hooks en `.githooks/` validan automáticamente:

- `pre-commit`: evita subir archivos generados (`build/`, `out/`, `.idea/`, `*.class`) y verifica la compilación de los `.java` en stage con Java 21.
- `commit-msg`: exige formato **Conventional Commits** y bloquea cualquier atribución de IA.
- `pre-push`: vuelve a verificar los mensajes de commit antes de subir cambios al remoto.

## Flujo de contribución

1. Crea una rama descriptiva desde `main` (por ejemplo: `feat/nuevo-ejercicio` o `fix/lexer-token`).
2. Coloca los nuevos parsers y sus clases de prueba dentro de `src/Parser/ejercicios/`.
3. Sigue las convenciones técnicas descritas en [doc/PARSER.md](doc/PARSER.md) (extender `AbstractParser`, un método por símbolo no terminal y verificación de `Token.FIN`).
4. Evita modificar `src/Lexer/` o `src/UI/` a menos que el cambio requiera nuevos tokens o ajustes explícitos en el analizador léxico o la interfaz.
5. Compila y ejecuta tus pruebas con Java 21 antes de hacer commit:

```powershell
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\TuEjercicio.java src\Parser\ejercicios\TestTuEjercicio.java
java -cp build\classes Parser.ejercicios.TestTuEjercicio
```

## Convención de commits y cero atribución de IA

Usa **Conventional Commits** (`<tipo>: <descripción breve>` o `<tipo>(<alcance>): <descripción breve>`):

| Tipo | Uso |
| ------ | ----- |
| `feat` | Nueva funcionalidad, gramática o ejercicio |
| `fix` | Corrección de errores en lexer, parsers o pruebas |
| `docs` | Cambios en documentación |
| `refactor` | Reestructuración de código sin cambiar comportamiento |
| `test` | Adición o ajuste de pruebas |
| `chore` | Tareas de mantenimiento, hooks o configuración |

> [!IMPORTANT]
> **Regla de cero atribución de IA:** Queda prohibido incluir `Co-Authored-By`, etiquetas, firmas o menciones a herramientas, asistentes o modelos de IA en los mensajes de commit y descripciones de Pull Requests. Todo commit con atribución de IA será rechazado por los hooks `commit-msg` y `pre-push`.

## Pull Requests

Antes de abrir un Pull Request, verifica lo siguiente:

- [ ] El código compila y pasa sus pruebas con Java 21.
- [ ] No hay archivos generados ni de IDE (`build/`, `out/`, `.idea/`, `*.class`) en el commit.
- [ ] Todos los commits siguen Conventional Commits y no contienen atribución de IA.
- [ ] La descripción del PR completa el template en `.github/PULL_REQUEST_TEMPLATE.md` indicando qué cambió y cómo probarlo.

## Resumen

<!-- Describe brevemente qué cambia este PR y por qué es necesario. -->

## Tipo de cambio

- [ ] `feat`: nueva funcionalidad, gramática o ejercicio
- [ ] `fix`: corrección de error en lexer, parser o pruebas
- [ ] `docs`: actualización de documentación
- [ ] `refactor`: reestructuración sin cambiar comportamiento
- [ ] `test`: adición o mejora de pruebas
- [ ] `chore`: configuración, hooks o mantenimiento

## Qué revisar primero

<!-- Indica los archivos principales y el orden sugerido para revisar. -->
- 

## Cómo se probó

```powershell
javac --release 21 -d build\classes -sourcepath src src\Parser\ejercicios\...
java -cp build\classes Parser.ejercicios....
```

## Checklist

- [ ] El código compila y pasa sus pruebas con **Java 21**.
- [ ] Los nuevos parsers y pruebas están en `src/Parser/ejercicios/` siguiendo [doc/PARSER.md](doc/PARSER.md).
- [ ] No se modificó `src/Lexer/` ni `src/UI/` sin requerimiento explícito.
- [ ] No se incluyeron archivos generados ni de IDE (`build/`, `out/`, `.idea/`, `*.class`).
- [ ] Todos los commits usan **Conventional Commits** y cumplen la regla de **cero atribución de IA**.

# Java Desde Cero a Experto

Proyecto de práctica que acompaña la guía completa de Java documentada en Obsidian.

## Requisitos

- JDK 21+
- Maven 3.9+
- VS Code con Extension Pack for Java

## Estructura

```
src/main/java/com/javadesdecero/
├── fundamentos/      → Variables, tipos, operadores, I/O
├── controlflujo/     → if, switch, loops
├── poo/              → Clases, herencia, polimorfismo
├── estructuras/      → Arrays, colecciones
├── excepciones/      → Try-catch, excepciones custom
├── pooavanzada/      → Generics, enums, reflection
├── strings/          → String, StringBuilder, regex
├── io/               → Archivos, streams I/O, NIO2
├── concurrencia/     → Threads, executors, virtual threads
├── moderno/          → Lambdas, streams API, records
├── colecciones/      → Collections framework avanzado
├── testing/          → JUnit 5, Mockito
├── patrones/         → Design patterns
└── database/         → JDBC, connection pool
```

## Cómo ejecutar

```bash
# Compilar
mvn compile

# Ejecutar una clase específica
mvn exec:java -Dexec.mainClass="com.javadesdecero.fundamentos.HolaMundo"

# Ejecutar tests
mvn test
```

## Documentación

La guía teórica completa está en: `Obsidian/Personal/Conocimiento/Java/`

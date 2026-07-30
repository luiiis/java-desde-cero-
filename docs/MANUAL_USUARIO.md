# Manual de Usuario - Java Desde Cero

## ¿Qué es este proyecto?

Colección de ejemplos prácticos de Java 21 organizados por tema, diseñados para aprender y repasar conceptos desde lo más básico hasta temas avanzados. Cada archivo es un programa ejecutable e independiente con salida clara por consola.

Este repositorio es el complemento práctico de la documentación teórica en Obsidian (`Conocimiento/Java/`).

## Requisitos

| Herramienta | Versión mínima | Verificar con |
|-------------|---------------|---------------|
| JDK | 21 | `java --version` |
| Maven | 3.9+ | `mvn --version` |

> **Nota:** El proyecto usa `--enable-preview` para features de Java 21 como Virtual Threads.

## Estructura del proyecto

```
java-desde-cero/
├── pom.xml
├── docs/
│   └── MANUAL_USUARIO.md          ← Este archivo
├── src/main/java/com/javadesdecero/
│   ├── fundamentos/               ← Variables, tipos, Scanner, printf
│   ├── controlflujo/              ← If, switch, loops
│   ├── poo/                       ← Clases, objetos, herencia
│   ├── pooavanzada/               ← Generics, enums, interfaces
│   ├── estructuras/               ← List, Map, Set, iteradores
│   ├── colecciones/               ← Streams avanzados, Collectors, Comparator
│   ├── strings/                   ← String, StringBuilder, regex
│   ├── excepciones/               ← Try-catch, excepciones custom
│   ├── io/                        ← Files API, lectura/escritura
│   ├── database/                  ← JDBC con H2 in-memory
│   ├── concurrencia/              ← Threads, ExecutorService, CompletableFuture
│   ├── patrones/                  ← Patrones de diseño
│   ├── moderno/                   ← Records, sealed, pattern matching
│   └── testing/                   ← (paquete para demos de testing)
└── src/test/java/com/javadesdecero/
    ├── CalculadoraTest.java       ← JUnit 5 básico
    └── testing/
        └── MiStackTest.java       ← TDD con estructura Stack
```

## Cómo compilar

```bash
mvn compile
```

Si hay errores de compilación, verificar que se usa JDK 21:
```bash
mvn compile -X | grep "source"
```

## Cómo ejecutar un ejemplo

Usar el plugin `exec:java` de Maven:

```bash
mvn -q exec:java -Dexec.mainClass="com.javadesdecero.fundamentos.HolaMundo"
```

El flag `-q` (quiet) reduce la salida de Maven para ver solo la salida del programa.

> **Nota:** Si el ejemplo usa `--enable-preview`, agregar:
> ```bash
> mvn -q exec:java -Dexec.mainClass="com.javadesdecero.concurrencia.ConcurrenciaDemo" -Dexec.args="" -Dexec.classpathScope="compile"
> ```

## Cómo ejecutar tests

```bash
# Todos los tests
mvn test

# Un test específico
mvn test -Dtest="CalculadoraTest"
mvn test -Dtest="com.javadesdecero.testing.MiStackTest"

# Con salida detallada
mvn test -Dsurefire.useFile=false
```

## Lista completa de clases ejecutables

| Clase | Paquete | Tema | Comando |
|-------|---------|------|---------|
| `HolaMundo` | fundamentos | Variables, tipos, Scanner, printf | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.fundamentos.HolaMundo"` |
| `ControlFlujo` | controlflujo | If, switch, for, while | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.controlflujo.ControlFlujo"` |
| `Empleado` | poo | Clases, herencia, polimorfismo | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.poo.Empleado"` |
| `GenericsDemo` | pooavanzada | Generics, bounded types | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.pooavanzada.GenericsDemo"` |
| `ColeccionesDemo` | estructuras | List, Map, Set, iteradores | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.estructuras.ColeccionesDemo"` |
| `ColeccionesAvanzadasDemo` | colecciones | Streams, Collectors, Comparator | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.colecciones.ColeccionesAvanzadasDemo"` |
| `StringsDemo` | strings | String, StringBuilder, regex | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.strings.StringsDemo"` |
| `ManejoErrores` | excepciones | Try-catch, excepciones custom | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.excepciones.ManejoErrores"` |
| `IODemo` | io | Files API, NIO, streams de archivo | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.io.IODemo"` |
| `DatabaseDemo` | database | JDBC, H2, PreparedStatement | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.database.DatabaseDemo"` |
| `ConcurrenciaDemo` | concurrencia | Threads, CompletableFuture, Virtual Threads | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.concurrencia.ConcurrenciaDemo"` |
| `PatronesDemo` | patrones | Patrones de diseño | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.patrones.PatronesDemo"` |
| `JavaModernoDemo` | moderno | Records, sealed, pattern matching | `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.moderno.JavaModernoDemo"` |

## Tests disponibles

| Test | Tema | Comando |
|------|------|---------|
| `CalculadoraTest` | JUnit 5 básico, assertions, excepciones | `mvn test -Dtest="CalculadoraTest"` |
| `MiStackTest` | TDD, estructura Stack genérica | `mvn test -Dtest="com.javadesdecero.testing.MiStackTest"` |

## Relación con la documentación en Obsidian

La teoría y conceptos están documentados en la bóveda de Obsidian:

```
Obsidian/Personal/Conocimiento/Java/
├── 01_Fundamentos/      → corresponde a: fundamentos/
├── 02_Control_Flujo/    → corresponde a: controlflujo/
├── 03_POO_Basica/       → corresponde a: poo/
├── 04_Estructuras_Datos/→ corresponde a: estructuras/, colecciones/
├── 05_Manejo_Errores/   → corresponde a: excepciones/
├── 06_POO_Avanzada/     → corresponde a: pooavanzada/
├── 07_Strings_Regex/    → corresponde a: strings/
├── 08_IO_Archivos/      → corresponde a: io/
└── ...
```

- **Obsidian:** teoría, reglas, snippets cortos, conexiones entre conceptos
- **Este repo:** código completo y ejecutable, ejemplos prácticos

## Cómo agregar un nuevo ejemplo

### Convenciones

1. **Paquete:** usar el paquete temático existente o crear uno nuevo bajo `com.javadesdecero`
2. **Nombre:** `NombreDescriptivo.java` (PascalCase, terminar en `Demo` si es demostración)
3. **Main:** toda clase ejecutable debe tener `public static void main(String[] args)`
4. **Estructura del archivo:**

```java
package com.javadesdecero.paquete;

// imports necesarios

/**
 * Descripción breve de qué demuestra este ejemplo.
 */
public class NombreDemo {

    public static void main(String[] args) {
        System.out.println("=== Título del tema ===\n");
        // código del ejemplo
    }
}
```

### Pasos

1. Crear el archivo en el paquete correspondiente
2. Verificar que compila: `mvn compile`
3. Ejecutar: `mvn -q exec:java -Dexec.mainClass="com.javadesdecero.paquete.NombreDemo"`
4. Agregar entrada en este manual (tabla de clases ejecutables)
5. Si corresponde, actualizar la nota en Obsidian con referencia al archivo

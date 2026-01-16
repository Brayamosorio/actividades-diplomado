# Patrones Creacionales - Sistema de Gestión de Estudiantes

Proyecto de ejemplo implementando los 3 patrones creacionales principales en Java.

## Patrones Implementados

| Patrón | Archivo | Propósito |
|--------|---------|-----------|
| Singleton | `AppLogger.java` | Logger único centralizado |
| Factory | `EstudianteFactory.java` | Crear tipos de estudiantes |
| Builder | `EstudianteAvanzado.java` | Construir objetos complejos |

## Estructura

```
src/
├── logger/
│   └── AppLogger.java
├── models/
│   ├── Estudiante.java
│   └── EstudianteAvanzado.java
├── factories/
│   └── EstudianteFactory.java
├── test/
│   ├── TestSingleton.java
│   ├── TestFactory.java
│   └── TestBuilder.java
└── Main.java
```

## Compilar y Ejecutar

```bash
# Compilar todo
javac -d out src/logger/*.java src/models/*.java src/factories/*.java src/test/*.java src/Main.java

# Ejecutar pruebas individuales
java -cp out test.TestSingleton
java -cp out test.TestFactory
java -cp out test.TestBuilder

# Ejecutar programa principal
java -cp out Main
```

## Descripción de Patrones

### Singleton (AppLogger)
- Única instancia global del logger
- Constructor privado
- Método estático `getInstance()`

### Factory (EstudianteFactory)
- Crea estudiantes sin exponer lógica de creación
- Tipos: PRESENCIAL, VIRTUAL, EJECUTIVO
- Cada tipo con ID y matrícula diferente

### Builder (EstudianteAvanzado)
- Construye objetos con muchos parámetros opcionales
- Method chaining fluido
- Código legible y mantenible

import logger.AppLogger;
import models.Estudiante;
import models.EstudianteAvanzado;
import factories.EstudianteFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("  SISTEMA DE GESTION DE ESTUDIANTES - PATRONES CREACIONALES");
        System.out.println("========================================================\n");
        
        AppLogger logger = AppLogger.getInstance();
        logger.info("Aplicacion iniciada");
        System.out.println();
        
        System.out.println("--- 1. FACTORY PATTERN: Crear estudiantes basicos ---\n");
        
        Estudiante estFactory1 = EstudianteFactory.crearEstudiante(
            "PRESENCIAL",
            "Ana Rodriguez",
            "ana.rodriguez@universidad.edu"
        );
        logger.info("Factory: Creado " + estFactory1.getNombre());
        System.out.println(estFactory1);
        System.out.println();
        
        Estudiante estFactory2 = EstudianteFactory.crearEstudiante(
            "VIRTUAL",
            "David Sanchez",
            "david.sanchez@universidad.edu"
        );
        logger.info("Factory: Creado " + estFactory2.getNombre());
        System.out.println(estFactory2);
        System.out.println();
        
        System.out.println("--- 2. BUILDER PATTERN: Crear estudiantes avanzados ---\n");
        
        EstudianteAvanzado estBuilder1 = new EstudianteAvanzado.Builder(
            "EST-ADV-001",
            "Sofia Espinosa",
            "sofia.espinosa@universidad.edu"
        )
        .telefono("3017778888")
        .ciudad("Cali")
        .programa("Ingenieria de Software")
        .promedio(4.8)
        .becado(true)
        .documento("1098765432")
        .build();
        
        logger.info("Builder: Creado " + estBuilder1.getNombre());
        System.out.println(estBuilder1);
        System.out.println();
        
        EstudianteAvanzado estBuilder2 = new EstudianteAvanzado.Builder(
            "EST-ADV-002",
            "Miguel Herrera",
            "miguel.herrera@universidad.edu"
        )
        .programa("Derecho")
        .ciudad("Barranquilla")
        .promedio(4.2)
        .build();
        
        logger.info("Builder: Creado " + estBuilder2.getNombre());
        System.out.println(estBuilder2);
        System.out.println();
        
        System.out.println("--- 3. SINGLETON PATTERN: Logger centralizado ---\n");
        
        logger.debug("Este es un mensaje de debug");
        logger.info("Este es un mensaje informativo");
        logger.error("Este es un mensaje de error");
        
        System.out.println();
        
        System.out.println("--- VERIFICACION FINAL ---\n");
        
        AppLogger logger2 = AppLogger.getInstance();
        if (logger == logger2) {
            System.out.println("Logger Singleton: Correctamente implementado");
            logger.info("Ambas instancias son la misma");
        }
        
        System.out.println("\n========================================================");
        System.out.println("                 FIN DE LA APLICACION                   ");
        System.out.println("========================================================");
        
        logger.info("Aplicacion finalizada");
    }
}

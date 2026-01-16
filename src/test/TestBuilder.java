package test;

import logger.AppLogger;
import models.EstudianteAvanzado;

public class TestBuilder {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA BUILDER PATTERN ===\n");
        
        AppLogger logger = AppLogger.getInstance();
        
        EstudianteAvanzado est1 = new EstudianteAvanzado.Builder(
            "EST001",
            "Juan Gonzalez",
            "juan.gonzalez@universidad.edu"
        ).build();
        
        logger.info("Estudiante basico creado");
        System.out.println(est1);
        System.out.println();
        
        EstudianteAvanzado est2 = new EstudianteAvanzado.Builder(
            "EST002",
            "Laura Martinez",
            "laura.martinez@universidad.edu"
        )
        .telefono("3015551234")
        .ciudad("Medellin")
        .pais("Colombia")
        .programa("Ingenieria de Software")
        .promedio(4.7)
        .becado(true)
        .documento("1023456789")
        .build();
        
        logger.info("Estudiante avanzado creado");
        System.out.println(est2);
        System.out.println();
        
        EstudianteAvanzado est3 = new EstudianteAvanzado.Builder(
            "EST003",
            "Carlos Ruiz",
            "carlos.ruiz@universidad.edu"
        )
        .programa("Administracion de Empresas")
        .promedio(3.9)
        .ciudad("Bogota")
        .build();
        
        logger.info("Otro estudiante creado");
        System.out.println(est3);
        System.out.println();
        
        System.out.println("EXITO: Builder Pattern funciona correctamente");
        System.out.println("\nVentajas del Builder:");
        System.out.println("  - Codigo legible y autodocumentado");
        System.out.println("  - Parametros opcionales sin confusion");
        System.out.println("  - Orden flexible (solo llamas lo que necesitas)");
        System.out.println("  - Facil mantener (agregar campos no rompe codigo)");
    }
}

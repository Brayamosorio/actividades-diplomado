package test;

import logger.AppLogger;
import models.Estudiante;
import factories.EstudianteFactory;

public class TestFactory {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA FACTORY PATTERN ===\n");
        
        AppLogger logger = AppLogger.getInstance();
        
        Estudiante est1 = EstudianteFactory.crearEstudiante(
            "PRESENCIAL", 
            "Juan Perez", 
            "juan@universidad.edu"
        );
        logger.info("Estudiante presencial creado: " + est1.getId());
        System.out.println(est1 + "\n");
        
        Estudiante est2 = EstudianteFactory.crearEstudiante(
            "VIRTUAL", 
            "Maria Garcia", 
            "maria@universidad.edu"
        );
        logger.info("Estudiante virtual creado: " + est2.getId());
        System.out.println(est2 + "\n");
        
        Estudiante est3 = EstudianteFactory.crearEstudiante(
            "EJECUTIVO", 
            "Carlos Lopez", 
            "carlos@universidad.edu"
        );
        logger.info("Estudiante ejecutivo creado: " + est3.getId());
        System.out.println(est3 + "\n");
        
        if (est1.getMatricula() == 5000000 && 
            est2.getMatricula() == 3000000 && 
            est3.getMatricula() == 8000000) {
            System.out.println("EXITO: Factory funciona correctamente");
            System.out.println("Cada tipo tiene matricula diferente");
        } else {
            System.out.println("ERROR: Matriculas incorrectas");
        }
    }
}

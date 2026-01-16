package test;

import logger.AppLogger;

public class TestSingleton {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA SINGLETON ===\n");
        
        AppLogger logger1 = AppLogger.getInstance();
        logger1.info("Primera instancia obtenida");
        
        AppLogger logger2 = AppLogger.getInstance();
        logger2.info("Segunda instancia obtenida");
        
        System.out.println("\n--- Verificacion de Singleton ---");
        System.out.println("Hashcode logger1: " + System.identityHashCode(logger1));
        System.out.println("Hashcode logger2: " + System.identityHashCode(logger2));
        
        if (logger1 == logger2) {
            System.out.println("\nEXITO: Singleton funciona correctamente");
            System.out.println("logger1 y logger2 son la misma instancia");
        } else {
            System.out.println("\nERROR: No son la misma instancia");
        }
        
        AppLogger logger3 = AppLogger.getInstance();
        logger3.error("Mensaje de error de prueba");
        logger3.debug("Mensaje de debug de prueba");
        
        if (logger1 == logger3 && logger2 == logger3) {
            System.out.println("\nTodas las instancias son identicas - Singleton verificado!");
        }
    }
}

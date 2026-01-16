package factories;

import models.Estudiante;

public class EstudianteFactory {
    
    private static int contadorPresencial = 1000;
    private static int contadorVirtual = 2000;
    private static int contadorEjecutivo = 3000;
    
    public static Estudiante crearEstudiante(String tipo, String nombre, String email) {
        switch(tipo.toUpperCase()) {
            case "PRESENCIAL":
                return new Estudiante(
                    "EST" + (contadorPresencial++),
                    nombre,
                    email,
                    "PRESENCIAL",
                    5000000
                );
            case "VIRTUAL":
                return new Estudiante(
                    "EST" + (contadorVirtual++),
                    nombre,
                    email,
                    "VIRTUAL",
                    3000000
                );
            case "EJECUTIVO":
                return new Estudiante(
                    "EST" + (contadorEjecutivo++),
                    nombre,
                    email,
                    "EJECUTIVO",
                    8000000
                );
            default:
                throw new IllegalArgumentException("Tipo de estudiante invalido: " + tipo);
        }
    }
}

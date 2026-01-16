package models;

public class Estudiante {
    private String id;
    private String nombre;
    private String email;
    private String tipo;
    private double matricula;
    
    public Estudiante(String id, String nombre, String email, String tipo, double matricula) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.tipo = tipo;
        this.matricula = matricula;
    }
    
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getTipo() { return tipo; }
    public double getMatricula() { return matricula; }
    
    @Override
    public String toString() {
        return "Estudiante{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", tipo='" + tipo + '\'' +
                ", matricula=" + matricula +
                '}';
    }
}

package models;

public class EstudianteAvanzado {
    
    private String id;
    private String nombre;
    private String email;
    private String telefono;
    private String ciudad;
    private String pais;
    private double promedio;
    private String programa;
    private boolean becado;
    private String documento;
    
    private EstudianteAvanzado(Builder builder) {
        this.id = builder.id;
        this.nombre = builder.nombre;
        this.email = builder.email;
        this.telefono = builder.telefono;
        this.ciudad = builder.ciudad;
        this.pais = builder.pais;
        this.promedio = builder.promedio;
        this.programa = builder.programa;
        this.becado = builder.becado;
        this.documento = builder.documento;
    }
    
    public static class Builder {
        private String id;
        private String nombre;
        private String email;
        private String telefono = "";
        private String ciudad = "";
        private String pais = "Colombia";
        private double promedio = 0.0;
        private String programa = "";
        private boolean becado = false;
        private String documento = "";
        
        public Builder(String id, String nombre, String email) {
            this.id = id;
            this.nombre = nombre;
            this.email = email;
        }
        
        public Builder telefono(String t) { this.telefono = t; return this; }
        public Builder ciudad(String c) { this.ciudad = c; return this; }
        public Builder pais(String p) { this.pais = p; return this; }
        public Builder promedio(double pr) { this.promedio = pr; return this; }
        public Builder programa(String prog) { this.programa = prog; return this; }
        public Builder becado(boolean b) { this.becado = b; return this; }
        public Builder documento(String d) { this.documento = d; return this; }
        
        public EstudianteAvanzado build() {
            return new EstudianteAvanzado(this);
        }
    }
    
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
    public String getCiudad() { return ciudad; }
    public String getPais() { return pais; }
    public double getPromedio() { return promedio; }
    public String getPrograma() { return programa; }
    public boolean isBecado() { return becado; }
    public String getDocumento() { return documento; }
    
    @Override
    public String toString() {
        return "EstudianteAvanzado{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", pais='" + pais + '\'' +
                ", promedio=" + promedio +
                ", programa='" + programa + '\'' +
                ", becado=" + becado +
                ", documento='" + documento + '\'' +
                '}';
    }
}

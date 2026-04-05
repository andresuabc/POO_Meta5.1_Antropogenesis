package Meta5_1.logica;

public abstract class Hominido {
    private String nombre;
    private String cronologia;
    private double capacidadCraneal;
    private String descripcion;
    private String datoCurioso;

    // CONSTRUCTOR
    public Hominido(String nombre, String cronologia, double capacidad, String descripcion, String datoCurioso) {
        this.nombre = nombre;
        this.cronologia = cronologia;
        this.capacidadCraneal = capacidad;
        this.descripcion = descripcion;
        this.datoCurioso = datoCurioso;
    }

    // METODOS GETTER
    public String getNombre() { return nombre; }
    public String getCronologia() { return cronologia; }
    public double getCapacidadCraneal() { return capacidadCraneal; }
    public String getDescripcion() { return descripcion; }
    public String getDatoCurioso() { return datoCurioso; }

    // METODO ABSTRACTO
    public abstract void mostrarFicha();
}
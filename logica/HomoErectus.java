package Meta5_1.logica;

public class HomoErectus extends Hominido {
    public HomoErectus() {
        super("Homo Erectus", 
              "2 m.a. - 117,000 a.C.", 
              900.0, 
              "Fue el primero en salir de Africa y usar herramientas complejas.", 
              "aprendio a cocinar con fuego");
    }

    @Override
    public void mostrarFicha() {
        System.out.println("\n=== FICHA: HOMO ERECTUS ===");
        System.out.println("Cronologia: " + getCronologia());
        System.out.println("Capacidad Craneal: " + getCapacidadCraneal() + "cc");
        System.out.println("Dato: " + getDescripcion());
    }
}
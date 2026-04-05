package Meta5_1.logica;

public class HomoSapiens extends Hominido {
    public HomoSapiens() {
        super("Homo Sapiens", 
              "300,000 a.C. - Actualidad", 
              1400.0, 
              "Nuestra especie actual, caracterizada por el pensamiento simbolico.", 
              "creo el arte y la musica");
    }

    @Override
    public void mostrarFicha() {
        System.out.println("\n=== FICHA: HOMO SAPIENS ===");
        System.out.println("Cronologia: " + getCronologia());
        System.out.println("Capacidad Craneal: " + getCapacidadCraneal() + "cc");
        System.out.println("Dato: " + getDescripcion());
    }
}
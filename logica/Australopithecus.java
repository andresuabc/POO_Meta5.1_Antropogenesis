package Meta5_1.logica;

public class Australopithecus extends Hominido {
    public Australopithecus() {
        super("Australopithecus", 
              "4.2 - 1.9 m.a.", 
              450.0, 
              "Caminaba en dos patas pero aun trepaba arboles.", 
              "su cerebro era pequeno, como una naranja");
    }

    @Override
    public void mostrarFicha() {
        System.out.println("\n=== FICHA: AUSTRALOPITHECUS ===");
        System.out.println("Cronologia: " + getCronologia());
        System.out.println("Capacidad Craneal: " + getCapacidadCraneal() + "cc");
        System.out.println("Dato: " + getDescripcion());
    }
}
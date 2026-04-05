package Meta5_1.datos;

import java.io.*;

public class Persistencia {
    private final String RUTA = "progreso.txt";

    public void guardarProgreso(String nombre) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA))) {
            bw.write(nombre);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public String cargarProgreso() {
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {
            return br.readLine();
        } catch (IOException e) {
            return "Investigador Nuevo";
        }
    }
}
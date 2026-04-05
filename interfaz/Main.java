package Meta5_1.interfaz;

import Meta5_1.logica.*;
import Meta5_1.datos.Persistencia;
import java.util.*;

public class Main {
    private static int puntosInvestigacion = 0;
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Persistencia archivo = new Persistencia();
        
        System.out.println("\n=========================================");
        System.out.println("       ANTROPOGENESIS: SIMULADOR         ");
        System.out.println("=========================================");
        
        String investigadorCargado = archivo.cargarProgreso();
        System.out.println(" -> Ultimo registro: " + investigadorCargado);
        
        System.out.print(" -> Ingresa tu nombre para iniciar: ");
        String investigador = leer.nextLine();
        archivo.guardarProgreso(investigador);

        Hominido hallazgoActual = null; 
        ArrayList<Hominido> catalogo = new ArrayList<>();
        catalogo.add(new Australopithecus()); 
        catalogo.add(new HomoErectus());      
        catalogo.add(new HomoSapiens());      

        boolean[] desbloqueados = {false, false, false};
        boolean salir = false;

        while (!salir) {
            try {
                System.out.println("\n*******************************************");
                System.out.println(" INVESTIGADOR: " + investigador.toUpperCase());
                System.out.println(" PRESUPUESTO ACTUAL: $" + puntosInvestigacion);
                System.out.println("*******************************************");
                System.out.println("  1. Realizar Expedicion (Estudiar)");
                System.out.println("  2. Responder Trivia (Ganar puntos)");
                System.out.println("  3. Entrar al Laboratorio (Desbloquear)");
                System.out.println("  4. Salir y Guardar");
                System.out.print("\n Selecciona una accion: ");

                int opcion = leer.nextInt();
                leer.nextLine(); 

                switch (opcion) {
                    case 1:
                        boolean explorando = true;
                        int contadorPistas = 0;
                        while (explorando) {
                            hallazgoActual = catalogo.get(contadorPistas % catalogo.size());
                            System.out.println("\n  =========================================");
                            System.out.println("        [ EXPLORACION EN EL TERRENO ]      ");
                            System.out.println("  =========================================");
                            System.out.println("    ESPECIE: " + hallazgoActual.getNombre());
                            System.out.println("    PISTA:   " + hallazgoActual.getDatoCurioso().toUpperCase());
                            System.out.println("  -----------------------------------------");
                            contadorPistas++;

                            if (contadorPistas >= 3) {
                                System.out.println("\n  *** CONOCIMIENTO COMPLETO! ***");
                                String ir = validarSN(leer, "  > Deseas ir a la TRIVIA ahora mismo? (s/n): ");
                                if (ir.equals("s")) {
                                    explorando = false;
                                    menuTrivia(hallazgoActual, catalogo, leer);
                                } else { explorando = false; }
                            } else {
                                String seguir = validarSN(leer, "  > Buscar siguiente pista? (s/n): ");
                                if (!seguir.equals("s")) explorando = false;
                            }
                        }
                        break;

                    case 2:
                        menuTrivia(hallazgoActual, catalogo, leer);
                        break;

                    case 3:
                        boolean enLab = true;
                        while (enLab) {
                            System.out.println("\n  -----------------------------------------");
                            System.out.println("        [ LABORATORIO DE DESBLOQUEO ]      ");
                            System.out.println("  -----------------------------------------");
                            int bloqueados = 0;
                            for (int i = 0; i < catalogo.size(); i++) {
                                String st = desbloqueados[i] ? "[DESBLOQUEADO]" : "[COSTO: 50]";
                                System.out.println("    " + (i + 1) + ". " + catalogo.get(i).getNombre() + " " + st);
                                if (!desbloqueados[i]) bloqueados++;
                            }
                            if (bloqueados == 0) {
                                System.out.println("\n  >> Felicidades! Arbol evolutivo completado.");
                                enLab = false; break;
                            }
                            System.out.print("\n  Selecciona (o 0 para salir): ");
                            int sel = leer.nextInt() - 1; leer.nextLine();
                            if (sel == -1) { enLab = false; }
                            else if (sel >= 0 && sel < catalogo.size()) {
                                if (desbloqueados[sel]) { catalogo.get(sel).mostrarFicha(); }
                                else if (puntosInvestigacion >= 50) {
                                    puntosInvestigacion -= 50;
                                    desbloqueados[sel] = true;
                                    System.out.println("\n  [!] DESBLOQUEO EXITOSO!");
                                    catalogo.get(sel).mostrarFicha();
                                } else {
                                    System.out.println("\n  [!] Necesitas 50 puntos.");
                                    enLab = false;
                                }
                            }
                        }
                        break;

                    case 4:
                        archivo.guardarProgreso(investigador);
                        System.out.println("\n  >> Progreso guardado. Adios!");
                        salir = true;
                        break;
                }
            } catch (Exception e) {
                System.out.println("\n  [!] ERROR: Entrada no valida.");
                leer.nextLine(); 
            }
        }
        leer.close();
    }

    public static String validarSN(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String res = sc.nextLine().trim().toLowerCase();
            if (res.equals("s") || res.equals("n")) return res;
            System.out.println("    [!] Opcion invalida. Intenta con 's' o 'n'.");
        }
    }

    public static void menuTrivia(Hominido actual, ArrayList<Hominido> lista, Scanner sc) {
        if (actual == null) {
            System.out.println("\n  [!] ERROR: Realiza una expedicion primero.");
            return;
        }
        Set<String> respondidas = new HashSet<>();
        boolean racha = true;
        
        // Banner de inicio de trivia
        System.out.println("\n  #########################################");
        System.out.println("         FASE DE EVALUACION: TRIVIA        ");
        System.out.println("  #########################################");

        while (racha) {
            System.out.println("\n    PREGUNTA: Que especie " + actual.getDatoCurioso() + "?");
            System.out.print("    TU RESPUESTA: ");
            String r = sc.nextLine().trim();

            if (r.equalsIgnoreCase(actual.getNombre())) {
                System.out.println("\n    CORRECTO! +$70 puntos agregados.");
                puntosInvestigacion += 70;
                respondidas.add(actual.getNombre());
                
                if (respondidas.size() >= lista.size()) {
                    System.out.println("\n    *** TRIVIA COMPLETADA! ***");
                    racha = false;
                } else {
                    for (Hominido h : lista) {
                        if (!respondidas.contains(h.getNombre())) {
                            actual = h; 
                            System.out.println("    Siguiente pregunta...");
                            break;
                        }
                    }
                }
            } else {
                System.out.println("\n    [X] INCORRECTO!");
                puntosInvestigacion = Math.max(0, puntosInvestigacion - 20);
                System.out.println("    Penalizacion: -$20 (Presupuesto actual: $" + puntosInvestigacion + ")");
                
                String rei = validarSN(sc, "\n    > Deseas reintentar esta pregunta? (s/n): ");
                if (rei.equals("n")) racha = false;
            }
        }
    }
}
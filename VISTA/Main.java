package VISTA;
import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

import CONTROL.ServiciosEscolares;
import MODELO.AltasUEA;
import MODELO.Bajas;
import MODELO.BajasUEA;
import MODELO.Constancia;
import MODELO.ExamenR;
import MODELO.Fecha;
import MODELO.ReposCredencial;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ServiciosEscolares> listaTramites = new ArrayList<>();
        cargarDesdeDat(listaTramites); // ← cargar datos previos

        boolean continuar = true;

        while (continuar) {
            System.out.println("SISTEMA DE SERVICIOS ESCOLARES");
            System.out.println("1. Alta de UEA");
            System.out.println("2. Baja de UEA");
            System.out.println("3. Baja general");
            System.out.println("4. Constancia");
            System.out.println("5. Examen de Recuperación");
            System.out.println("6. Reposición de Credencial");
            System.out.println("7. Mostrar trámites guardados");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            ServiciosEscolares tramiteRealizado = null;

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Matrícula: "); String matricula = sc.nextLine();
                    System.out.print("División: "); String division = sc.nextLine();
                    System.out.print("Carrera: "); String carrera = sc.nextLine();
                    System.out.print("Nombre de la UEA: "); String nombreUEA = sc.nextLine();
                    System.out.print("Clave de la UEA: "); int claveUEA = sc.nextInt(); sc.nextLine();
                    System.out.print("Estado de solicitud: "); String estadoSol = sc.nextLine();

                    tramiteRealizado = new AltasUEA(matricula, nombre, estadoSol, division, carrera, nombreUEA, claveUEA);
                }
                case 2 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Matrícula: "); String matricula = sc.nextLine();
                    System.out.print("División: "); String division = sc.nextLine();
                    System.out.print("Carrera: "); String carrera = sc.nextLine();
                    System.out.print("Nombre de la UEA: "); String nombreUEA = sc.nextLine();
                    System.out.print("Clave de la UEA: "); int claveUEA = sc.nextInt(); sc.nextLine();
                    System.out.print("Motivo de la baja: "); String motivo = sc.nextLine();
                    System.out.print("Estado de solicitud: "); String estadoSol = sc.nextLine();

                    tramiteRealizado = new BajasUEA("Baja UEA", matricula, nombre, estadoSol, division, carrera, nombreUEA, claveUEA, motivo);
                }
                case 3 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Matrícula: "); String matricula = sc.nextLine();
                    System.out.print("División: "); String division = sc.nextLine();
                    System.out.print("Carrera: "); String carrera = sc.nextLine();
                    System.out.print("Tipo de baja: "); String tipo = sc.nextLine();
                    System.out.print("Periodo: "); String periodo = sc.nextLine();
                    System.out.print("Estado de solicitud: "); String estadoSol = sc.nextLine();

                    tramiteRealizado = new Bajas(matricula, nombre, estadoSol, division, carrera, tipo, periodo);
                }
                case 4 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Matrícula: "); String matricula = sc.nextLine();
                    System.out.print("División: "); String division = sc.nextLine();
                    System.out.print("Carrera: "); String carrera = sc.nextLine();
                    System.out.print("Tipo de constancia: "); String tipoC = sc.nextLine();
                    System.out.print("Estado de solicitud: "); String estadoSol = sc.nextLine();

                    tramiteRealizado = new Constancia(matricula, nombre, estadoSol, division, carrera, tipoC);
                }
                case 5 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Matrícula: "); String matricula = sc.nextLine();
                    System.out.print("División: "); String division = sc.nextLine();
                    System.out.print("Carrera: "); String carrera = sc.nextLine();
                    System.out.print("Código UEA: "); int codUEA = sc.nextInt(); sc.nextLine();
                    System.out.print("Nombre de la UEA: "); String nombreUEA = sc.nextLine();
                    System.out.print("Día: "); int dia = sc.nextInt();
                    System.out.print("Mes: "); int mes = sc.nextInt();
                    System.out.print("Año: "); int año = sc.nextInt(); sc.nextLine();
                    System.out.print("Pago: "); double pago = sc.nextDouble(); sc.nextLine();
                    System.out.print("Estado de solicitud: "); String estadoSol = sc.nextLine();

                    Fecha fecha = new Fecha(dia, mes, año);
                    tramiteRealizado = new ExamenR("Examen Recuperacion", matricula, nombre, estadoSol, division, carrera, codUEA, nombreUEA, fecha, pago);
                }
                 case 6 -> {
                    System.out.print("Nombre: "); String nombre = sc.nextLine();
                    System.out.print("Matricula: "); String matricula = sc.nextLine();
                    System.out.print("Division: "); String division = sc.nextLine();
                    System.out.print("Carrera: "); String carrera = sc.nextLine();
                    System.out.print("Motivo de reposicion: "); String motivo = sc.nextLine();
                    System.out.print("Pago: "); double pago = sc.nextDouble();
                    System.out.print("Día entrega: "); int dia = sc.nextInt();
                    System.out.print("Mes entrega: "); int mes = sc.nextInt();
                    System.out.print("Año entrega: "); int año = sc.nextInt(); sc.nextLine();
                    System.out.print("Estado de solicitud: "); String estadoSol = sc.nextLine();

                    Fecha fechaEnt = new Fecha(dia, mes, año);
                    tramiteRealizado = new ReposCredencial(matricula, nombre, estadoSol, division, carrera, motivo, pago, fechaEnt);
                }
                case 7 -> {
                    System.out.println("\n--- TRÁMITES REALIZADOS (desde DAT) ---");
                    for (ServiciosEscolares s : listaTramites) {
                    s.mostrarInfo();
                    System.out.println("----------------------");
    }

    guardarEnJson(listaTramites, "tramites.json");
                }
                case 8 -> {
                    continuar = false;
                    System.out.println("Gracias por usar el sistema.");
                }
                default -> System.out.println("Opción no válida.");
            }

            if (opcion >= 1 && opcion <= 6) {
                listaTramites.add(tramiteRealizado);
                guardarEnArchivo(listaTramites, "tramites.txt");
                guardarEnDat(listaTramites, "tramites.dat");
                guardarLog(tramiteRealizado, "sistemalog.txt");
            }

            if (opcion != 8) {
                System.out.print("\n¿Desea realizar otro trámite? (s/n): ");
                if (!sc.nextLine().equalsIgnoreCase("s")) continuar = false;
            }
        }
        sc.close();
    }

    // genera el txt donde se visualiza el tramite a realizar
    public static void guardarEnArchivo(ArrayList<ServiciosEscolares> lista, String nombreArchivo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (ServiciosEscolares s : lista) {
                pw.println(s.toFileString());
                pw.println("----------------------");
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo: " + e.getMessage());
        }
    }

    public static void leerArchivo(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) System.out.println(linea);
        } catch (IOException e) {
            System.out.println("No se pudo leer: " + e.getMessage());
        }
    }

    // crea el json
    public static void guardarEnJson(ArrayList<ServiciosEscolares> lista, String nombreArchivo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {

            pw.println("[");
            for (int i = 0; i < lista.size(); i++) {
                ServiciosEscolares s = lista.get(i);

                pw.println("  {");
                pw.println("    \"tipo\": \"" + s.getClass().getSimpleName() + "\",");
                pw.println("    \"datos\": \"" + s.toFileString().replace("\n", "\\n").replace("\"", "\\\"") + "\"");

                if (i == lista.size() - 1)
                    pw.println("  }");
                else
                    pw.println("  },");
            }
            pw.println("]");
        } catch (IOException e) {
            System.out.println("Error JSON: " + e.getMessage());
        }
    }

    // crea el dat donde se guardan los objetos 
    public static void guardarEnDat(ArrayList<ServiciosEscolares> lista, String archivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(lista);
        } catch (Exception e) {
            System.out.println("Error DAT: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void cargarDesdeDat(ArrayList<ServiciosEscolares> lista) {
        File f = new File("tramites.dat");
        if (!f.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            lista.addAll((ArrayList<ServiciosEscolares>) ois.readObject());
        } catch (Exception e) {
            System.out.println("Error cargando DAT: " + e.getMessage());
        }
    }

    // crea el txt donde esta el log 
    public static void guardarLog(ServiciosEscolares tramite, String archivo) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(archivo, true))) {

        LocalDate fecha = LocalDate.now();
        LocalTime hora = LocalTime.now();

        //fecha
        String f = fecha.format(DateTimeFormatter.ofPattern("ddMMyyyy"));

        // hora 
        String h = hora.format(DateTimeFormatter.ofPattern("HHmmss"));

        pw.println("[" + f + "][" + h + "] TRÁMITE: " + tramite.getClass().getSimpleName());

    } catch (IOException e) {
        System.out.println("Error log: " + e.getMessage());
    }
}

}


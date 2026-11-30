package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Busca en qué carrera está inscrito un alumno actualmente
    public static Carrera buscarCarreraDeAlumno(String matricula, ArrayList<Carrera> carreras) {
        for (Carrera c : carreras) {
            if (c.buscarAlumno(matricula) != null) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Catálogo de carreras disponibles
        ArrayList<Carrera> carreras = new ArrayList<>();
        Carrera software = new Carrera("Ingeniería en Software");
        Carrera artes = new Carrera("Licenciatura en Artes");
        Carrera administracion = new Carrera("Administración de Empresas");

        carreras.add(software);
        carreras.add(artes);
        carreras.add(administracion);

        // Datos iniciales de prueba
        software.agregarAlumno(new Alumno("Ana López", "A01", 3));
        software.agregarAlumno(new Alumno("Carlos Ruiz", "A02", 2));
        artes.agregarAlumno(new Alumno("Sofía Méndez", "B01", 4));

        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\nSISTEMA DE GESTIÓN ACADÉMICA");
            System.out.println("1. Consultar información de un alumno");
            System.out.println("2. Solicitar y procesar cambio de carrera");
            System.out.println("3. Ver padrón de alumnos por carrera");
            System.out.println("4. Registrar nuevo alumno");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1: // CONSULTA
                    System.out.print("Ingresa la matrícula a consultar (ej. A01, A02, B01): ");
                    String matConsulta = sc.nextLine();
                    Carrera carreraActual = buscarCarreraDeAlumno(matConsulta, carreras);

                    if (carreraActual != null) {
                        Alumno a = carreraActual.buscarAlumno(matConsulta);
                        System.out.println("\nAlumno encontrado");
                        System.out.println(a);
                        System.out.println("Carrera adscrita: " + carreraActual.nombre);
                    } else {
                        System.out.println("No se encontró ningún alumno con esa matrícula.");
                    }
                    break;

                case 2: // CAMBIO DE CARRERA (BAJA EN ORIGEN -> ALTA EN DESTINO)
                    System.out.print("Ingresa la matrícula del alumno que cambia de carrera: ");
                    String matCambio = sc.nextLine();
                    Carrera origen = buscarCarreraDeAlumno(matCambio, carreras);

                    if (origen == null) {
                        System.out.println("No se encontró ningún alumno con la matrícula " + matCambio);
                        break;
                    }

                    System.out.println("Carrera origen actual: " + origen.nombre);
                    System.out.println("Selecciona la carrera destino:");
                    for (int i = 0; i < carreras.size(); i++) {
                        System.out.println((i + 1) + ". " + carreras.get(i).nombre);
                    }
                    System.out.print("Número de carrera destino: ");

                    int indiceDestino;
                    try {
                        indiceDestino = Integer.parseInt(sc.nextLine()) - 1;
                    } catch (NumberFormatException e) {
                        System.out.println("Selección inválida.");
                        break;
                    }

                    if (indiceDestino < 0 || indiceDestino >= carreras.size()) {
                        System.out.println("La carrera seleccionada no existe.");
                        break;
                    }

                    Carrera destino = carreras.get(indiceDestino);

                    if (origen == destino) {
                        System.out.println("El alumno ya pertenece a " + destino.nombre + ".");
                        break;
                    }

                    // 1. Baja en carrera origen
                    Alumno alumnoTransferido = origen.darDeBaja(matCambio);
                    // 2. Alta en carrera destino
                    destino.agregarAlumno(alumnoTransferido);

                    System.out.println("\nCambio procesado con éxito:");
                    System.out.println("- Baja realizada en: " + origen.nombre);
                    System.out.println("- Alta realizada en: " + destino.nombre);
                    break;

                case 3: // VER LISTAS POR CARRERA
                    for (Carrera c : carreras) {
                        c.mostrarAlumnos();
                    }
                    break;

                case 4: // REGISTRAR NUEVO ALUMNO
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();

                    if (buscarCarreraDeAlumno(matricula, carreras) != null) {
                        System.out.println("Ya existe un alumno registrado con esa matrícula.");
                        break;
                    }

                    System.out.print("Cuatrimestre actual (número): ");
                    int cuatri;
                    try {
                        cuatri = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Cuatrimestre inválido.");
                        break;
                    }

                    System.out.println("Selecciona la carrera de adscripción:");
                    for (int i = 0; i < carreras.size(); i++) {
                        System.out.println((i + 1) + ". " + carreras.get(i).nombre);
                    }
                    System.out.print("Número de carrera: ");

                    int idxCarrera;
                    try {
                        idxCarrera = Integer.parseInt(sc.nextLine()) - 1;
                    } catch (NumberFormatException e) {
                        System.out.println("Selección inválida.");
                        break;
                    }

                    if (idxCarrera >= 0 && idxCarrera < carreras.size()) {
                        carreras.get(idxCarrera).agregarAlumno(new Alumno(nombre, matricula, cuatri));
                        System.out.println("Alumno registrado correctamente.");
                    } else {
                        System.out.println("Carrera inválida.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }
}
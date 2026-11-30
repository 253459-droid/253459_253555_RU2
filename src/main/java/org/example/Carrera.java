package org.example;

import java.util.ArrayList;

public class Carrera {
    String nombre;
    ArrayList<Alumno> alumnos = new ArrayList<>();

    public Carrera(String nombre) {
        this.nombre = nombre;
    }

    public void agregarAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }

    public Alumno buscarAlumno(String matricula) {
        for (Alumno a : alumnos) {
            if (a.matricula.equalsIgnoreCase(matricula)) {
                return a;
            }
        }
        return null;
    }

    public Alumno darDeBaja(String matricula) {
        Alumno encontrado = buscarAlumno(matricula);
        if (encontrado != null) {
            alumnos.remove(encontrado);
        }
        return encontrado;
    }

    public void mostrarAlumnos() {
        System.out.println(nombre + ": " + alumnos);
    }
}
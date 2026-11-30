package org.example;

public class Alumno {
    String nombre;
    String matricula;
    int cuatrimestre;

    public Alumno(String nombre, String matricula, int cuatrimestre) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.cuatrimestre = cuatrimestre;
    }

    @Override
    public String toString() {
        return matricula + " - " + nombre + " (" + cuatrimestre + "° cuatrimestre)";
    }
}

package org.example;

public class Estudiante {

    private Long id;
    private String nombre;
    private String carrera;

    public Estudiante(Long id, String nombre, String carrera) {
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }
}
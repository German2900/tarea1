package org.example;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstudianteService {

    private List<Estudiante> estudiantes = new ArrayList<>();

    public EstudianteService() {
        estudiantes.add(new Estudiante(1L, "Juan Pérez", "Sistemas"));
        estudiantes.add(new Estudiante(2L, "Ana López", "Contabilidad"));
        estudiantes.add(new Estudiante(3L, "Carlos Ruiz", "Derecho"));
    }

    public List<Estudiante> obtenerEstudiantes() {
        return estudiantes;
    }

    public Estudiante obtenerPorId(Long id) {
        return estudiantes.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
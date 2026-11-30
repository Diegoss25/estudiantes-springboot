package com.etitc.estudiantes.servicio;

import com.etitc.estudiantes.modelo.Estudiante;
import java.util.List;

public interface IEstudianteServicio {
    List<Estudiante> listarEstudiantes();
    Estudiante buscarEstudiantePorId(Integer idEstudiante);
    void guardarEstudiante(Estudiante estudiante);
    void eliminarEstudiante(Estudiante estudiante);
}
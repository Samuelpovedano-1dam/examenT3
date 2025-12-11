/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servicio;

import com.mycompany.entidad.EstudianteBean;
import java.util.List;

/**
 *
 * @author usuario
 */
public interface IServicioEstudiante {
    List<EstudianteBean> getAllEstudiantes();

    List<EstudianteBean> getEstudianteByName(String nombre);

    EstudianteBean saveEstudiante(EstudianteBean estudiante);

    EstudianteBean getEstudianteById(Long id);

    EstudianteBean updateEstudiante(EstudianteBean estudiante);

    void deleteEstudianteById(Long id);
    
    // NUEVO MÉTODO PARA EXPORTAR
    String exportAllEstudiantesToText();
}
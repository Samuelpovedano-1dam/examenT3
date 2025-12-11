/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servicio;

import com.mycompany.dao.IDAO_Estudiante;
import com.mycompany.entidad.EstudianteBean;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author usuario
 */
@Service
public class ServicioEstudiante implements IServicioEstudiante {

    private IDAO_Estudiante estudianteRepository;

    public ServicioEstudiante(IDAO_Estudiante estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public List<EstudianteBean> getAllEstudiantes() {
        return estudianteRepository.findAllByOrderByIdAsc();
    }

    @Override
    public EstudianteBean saveEstudiante(EstudianteBean estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Override
    public EstudianteBean getEstudianteById(Long id) {
        return estudianteRepository.findById(id).get();
    }

    @Override
    public EstudianteBean updateEstudiante(EstudianteBean estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Override
    public void deleteEstudianteById(Long id) {
        estudianteRepository.deleteById(id);
    }

    @Override
    public List<EstudianteBean> getEstudianteByName(String nombre) {
        // CORRECCIÓN: Añadir comodines % para que el operador LIKE funcione
        String searchString = "%" + nombre + "%"; 
        return estudianteRepository.findByNameContaining(searchString);
    }
    
    @Override
    public String exportAllEstudiantesToText() {
        List<EstudianteBean> estudiantes = getAllEstudiantes();
        StringBuilder sb = new StringBuilder();
        
        // Cabecera del archivo de texto
        sb.append("ID\tNOMBRE\tAPELLIDOS\tEMAIL\n");
        sb.append("------------------------------------------------------------------\n");
        
        // Contenido
        for (EstudianteBean estudiante : estudiantes) {
            sb.append(estudiante.getId())
              .append("\t")
              .append(estudiante.getNombre())
              .append("\t")
              .append(estudiante.getApellidos())
              .append("\t")
              .append(estudiante.getEmail())
              .append("\n");
        }
        
        return sb.toString();
    }
}
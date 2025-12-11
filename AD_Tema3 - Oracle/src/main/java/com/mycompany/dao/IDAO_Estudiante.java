/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dao;

import com.mycompany.entidad.EstudianteBean;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author usuario
 */
public interface IDAO_Estudiante extends JpaRepository<EstudianteBean, Long>{
    
    List<EstudianteBean> findAllByOrderByIdAsc();
    
    // CORRECCIÓN: Se utiliza :nombre en ambas condiciones de la cláusula WHERE.
    @Query("FROM EstudianteBean s WHERE s.nombre LIKE :nombre OR s.apellidos LIKE :nombre")
    public List<EstudianteBean> findByNameContaining(@Param("nombre") String nombre);
}
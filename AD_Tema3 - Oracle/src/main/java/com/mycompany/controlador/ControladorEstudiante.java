/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlador;

/**
 *
 * @author usuario
 */
import com.mycompany.entidad.EstudianteBean;
import com.mycompany.servicio.ServicioEstudiante;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorEstudiante {

    @Autowired
    private ServicioEstudiante estudianteService;

    public ControladorEstudiante(ServicioEstudiante estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("estudiantes", estudianteService.getAllEstudiantes());
        return "vista_lista_estudiantes";
    }

    @GetMapping("/estudiantes")
    public String listEstudiantes(Model model, 
                                  @RequestParam(value = "nombre", required = false) String nombre) { 
        
        if (nombre != null && !nombre.isEmpty()) {
            model.addAttribute("estudiantes", estudianteService.getEstudianteByName(nombre));
            model.addAttribute("nombreBusqueda", nombre);
        } else {
            model.addAttribute("estudiantes", estudianteService.getAllEstudiantes());
        }
        
        return "vista_lista_estudiantes";
    }

    @GetMapping("/estudiantes/exportar")
    public void exportEstudiantes(HttpServletResponse response) throws IOException {
        String data = estudianteService.exportAllEstudiantesToText();

        // Configurar la respuesta HTTP para forzar la descarga de un archivo de texto
        response.setContentType("text/plain");
        response.setHeader("Content-Disposition", "attachment; filename=\"estudiantes.txt\"");
        
        // Escribir los datos en el cuerpo de la respuesta
        response.getWriter().write(data);
        response.getWriter().flush();
    }

    @GetMapping("/estudiantes/new")
    public String createEstudianteForm(Model model) {
        // este objeto Estudiante almacenara los valores
        EstudianteBean estudiante = new EstudianteBean();
        
        model.addAttribute("estudiante", estudiante);
        return "form_alta_estudiante";
    }

    @PostMapping("/estudiantes/save") 
    public String saveEstudiante(@ModelAttribute("estudiante") EstudianteBean estudiante) {
        estudianteService.saveEstudiante(estudiante);
        return "redirect:/estudiantes";
    }

    @GetMapping("/estudiantes/edit/{id}")
    public String editEstudianteForm(@PathVariable Long id, Model model) {
        EstudianteBean st = estudianteService.getEstudianteById(id);
        model.addAttribute("estudiante", st);
        return "form_modificacion_estudiante";
    }

    @PostMapping("/estudiantes/update/{id}")
    public String updateEstudiante(@PathVariable Long id, 
                                 @ModelAttribute("estudiante") EstudianteBean estudiante,
                                 Model model) {
        // sacar el estudiante de la b.d. por el id
        EstudianteBean existentEstudiante = estudianteService.getEstudianteById(id);
        // cargarlo
        existentEstudiante.setId(id);
        existentEstudiante.setNombre(estudiante.getNombre());
        existentEstudiante.setApellidos(estudiante.getApellidos());
        existentEstudiante.setEmail(estudiante.getEmail());

        // guardar el estudiante actualizado
        estudianteService.updateEstudiante(existentEstudiante);

        return "redirect:/estudiantes";
    }

    @GetMapping("/estudiantes/delete/{id}")
    public String deleteEstudiante(@PathVariable Long id) {
        estudianteService.deleteEstudianteById(id);
        return "redirect:/estudiantes";
    }
    
    
}
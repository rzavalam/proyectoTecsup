package pe.edu.tecsup.mvp.app.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.tecsup.mvp.app.modelo.Tarea;
import pe.edu.tecsup.mvp.app.modelo.TareaServicio;
import pe.edu.tecsup.mvp.app.presentador.TareaPresentador;
import pe.edu.tecsup.mvp.app.vista.TareaVista;

import java.util.List;


@Controller
@RequestMapping("/mvc")
public class TareaControlador {
    private final TareaPresentador presentador;
    private final TareaVista vista;

    public TareaControlador(TareaPresentador presentador, TareaVista vista) {
        this.presentador = presentador;
        this.vista = vista;
    }

    // Listar tareas
    @GetMapping
    public String listar(Model model) {
        presentador.setVista(vista);   // conectar vista
        presentador.cargarTareas();   // lógica en el presenter
        model.addAttribute("tasks", vista.getTareas());
        return "mvc/lista";
    }

    // Crear tarea
    @PostMapping
    public String crear(@RequestParam String titulo) {
        presentador.crearTarea(titulo);
        return "redirect:/mvc";
    }

    // Completar tarea
    @PostMapping("/{id}/completar")
    public String completar(@PathVariable Long id) {
        presentador.completarTarea(id);
        return "redirect:/mvc";
    }

    // Eliminar tarea
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        presentador.eliminarTarea(id);
        return "redirect:/mvc";
    }


}

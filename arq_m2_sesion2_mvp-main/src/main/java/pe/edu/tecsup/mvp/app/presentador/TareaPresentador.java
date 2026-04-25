package pe.edu.tecsup.mvp.app.presentador;

import org.springframework.stereotype.Component;
import pe.edu.tecsup.mvp.app.modelo.Tarea;
import pe.edu.tecsup.mvp.app.modelo.TareaServicio;
import pe.edu.tecsup.mvp.app.vista.TareaVista;

import java.util.List;


@Component
public class TareaPresentador {

    private final TareaServicio tareaServicio;
    private TareaVista tareaVista;


    public TareaPresentador(TareaServicio tareaServicio) {
        this.tareaServicio = tareaServicio;
    }

    public void setVista(TareaVista vista) {
        this.tareaVista = vista;
    }

    public void cargarTareas() {
        List<Tarea> tareas = tareaServicio.listar();
        tareaVista.setTareas(tareas);
    }

    public void crearTarea(String titulo) {
        tareaServicio.crear(titulo);
    }

    public void completarTarea(Long id) {
        tareaServicio.completar(id);
    }

    public void eliminarTarea(Long id) {
        tareaServicio.eliminar(id);
    }
}

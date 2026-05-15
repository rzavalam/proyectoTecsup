package pe.edu.tecsup.mvp.app.modelo;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TareaRepositorio {
    // "Base de datos" en memoria
    private Map<Long, Tarea> tareas = new HashMap<>();
    private Long currentId = 1L;

    // Constructor: agregar datos de ejemplo
    public TareaRepositorio() {
        save(new Tarea(null, "Aprender Spring MVC"));
        save(new Tarea(null, "Crear proyecto de ejemplo"));
        save(new Tarea(null, "Estudiar Thymeleaf"));
    }
    // Obtener todas las tareas
    public List<Tarea> findAll() {
        return new ArrayList<>(tareas.values());
    }

    // Buscar por ID
    public Optional<Tarea> findById(Long id) {
        return Optional.ofNullable(tareas.get(id));
    }

    // Guardar (crear o actualizar)
    public Tarea save(Tarea task) {
        if (task.getId() == null) {
            task.setId(currentId++);
        }
        tareas.put(task.getId(), task);
        return task;
    }

    // Eliminar por ID
    public void deleteById(Long id) {
        tareas.remove(id);
    }


}

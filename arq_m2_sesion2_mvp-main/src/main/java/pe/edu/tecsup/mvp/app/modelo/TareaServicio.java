package pe.edu.tecsup.mvp.app.modelo;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaServicio {

    private final TareaRepositorio repository;

    public TareaServicio(TareaRepositorio repository) {
        this.repository = repository;
    }

    public List<Tarea> listar() {
        return repository.findAll();
    }

    public void crear(String titulo) {
        Tarea task = new Tarea(null, titulo);
        repository.save(task);
    }

    public void completar(Long id) {
        Tarea task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
        task.setCompletada(true);
        repository.save(task);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

}

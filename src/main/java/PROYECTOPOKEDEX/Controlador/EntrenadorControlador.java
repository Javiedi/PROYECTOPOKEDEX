package PROYECTOPOKEDEX.Controlador;

import org.springframework.web.bind.annotation.*;

import PROYECTOPOKEDEX.Entidades.Entrenador;
import PROYECTOPOKEDEX.Servicio.EntrenadorService;

import java.util.List;

@RestController
@RequestMapping("/entrenadores")
public class EntrenadorControlador {

    private final EntrenadorService service;

    public EntrenadorControlador(EntrenadorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Entrenador> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Entrenador getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Entrenador create(@RequestBody Entrenador entrenador) {
        return service.save(entrenador);
    }

    @PutMapping("/{id}")
    public Entrenador update(@PathVariable Long id,
            @RequestBody Entrenador entrenador) {

        return service.update(id, entrenador);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

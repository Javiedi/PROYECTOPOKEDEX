package PROYECTOPOKEDEX.Controlador;

import org.springframework.web.bind.annotation.*;

import PROYECTOPOKEDEX.Entidades.Tipo;
import PROYECTOPOKEDEX.Servicio.TipoService;

import java.util.List;

@RestController
@RequestMapping("/tipos")
public class TipoControlador {

    private final TipoService service;

    public TipoControlador(TipoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tipo> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Tipo getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Tipo create(@RequestBody Tipo tipo) {
        return service.save(tipo);
    }

    @PutMapping("/{id}")
    public Tipo update(@PathVariable Long id,
            @RequestBody Tipo tipo) {

        return service.update(id, tipo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

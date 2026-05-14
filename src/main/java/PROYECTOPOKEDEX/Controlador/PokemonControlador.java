package PROYECTOPOKEDEX.Controlador;

import org.springframework.web.bind.annotation.*;

import PROYECTOPOKEDEX.Entidades.Pokemon;
import PROYECTOPOKEDEX.Servicio.PokemonService;

import java.util.List;

@RestController
@RequestMapping("/pokemon")
public class PokemonControlador {

    private final PokemonService service;

    public PokemonControlador(PokemonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pokemon> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Pokemon getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Pokemon create(@RequestBody Pokemon pokemon) {
        return service.save(pokemon);
    }

    @PutMapping("/{id}")
    public Pokemon update(@PathVariable Long id,
            @RequestBody Pokemon pokemon) {

        return service.update(id, pokemon);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

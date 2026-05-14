package PROYECTOPOKEDEX.Servicio;

import PROYECTOPOKEDEX.Entidades.Pokemon;
import PROYECTOPOKEDEX.Repositorio.PokemonRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonService {

    private final PokemonRepositorio repository;

    public PokemonService(PokemonRepositorio repository) {
        this.repository = repository;
    }

    public List<Pokemon> findAll() {
        return repository.findAll();
    }

    public Pokemon findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Pokemon save(Pokemon pokemon) {
        return repository.save(pokemon);
    }

    public Pokemon update(Long id, Pokemon pokemonActualizado) {

        Pokemon pokemon = repository.findById(id).orElse(null);

        if (pokemon == null) {
            return null;
        }

        pokemon.setNombre(pokemonActualizado.getNombre());
        pokemon.setNivel(pokemonActualizado.getNivel());
        pokemon.setHabilidad(pokemonActualizado.getHabilidad());

        return repository.save(pokemon);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

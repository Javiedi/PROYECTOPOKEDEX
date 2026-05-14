package PROYECTOPOKEDEX;

import PROYECTOPOKEDEX.Repositorio.EntrenadorRepositorio;
import PROYECTOPOKEDEX.Repositorio.PokemonRepositorio;
import PROYECTOPOKEDEX.Repositorio.TipoRepositorio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DATALOADER {

    @Bean
    CommandLineRunner initData(PokemonRepositorio pokemonRepository,
            TipoRepositorio tipoRepository,
            EntrenadorRepositorio entrenadorRepository) {

        return args -> {

            pokemonRepository.save(new PROYECTOPOKEDEX.Entidades.Pokemon(null,
                    "Pikachu",
                    25,
                    "Electricidad"));

            pokemonRepository.save(new PROYECTOPOKEDEX.Entidades.Pokemon(null,
                    "Charizard",
                    50,
                    "Fuego"));

            tipoRepository.save(new PROYECTOPOKEDEX.Entidades.Tipo(null,
                    "Electrico",
                    "Ataques electricos"));

            tipoRepository.save(new PROYECTOPOKEDEX.Entidades.Tipo(null,
                    "Fuego",
                    "Ataques de fuego"));

            entrenadorRepository.save(new PROYECTOPOKEDEX.Entidades.Entrenador(null,
                    "Ash",
                    16,
                    "Pueblo Paleta"));

            entrenadorRepository.save(new PROYECTOPOKEDEX.Entidades.Entrenador(null,
                    "Brock",
                    18,
                    "Ciudad Plateada"));
        };
    }
}

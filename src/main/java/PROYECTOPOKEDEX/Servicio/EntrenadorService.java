package PROYECTOPOKEDEX.Servicio;

import PROYECTOPOKEDEX.Entidades.Entrenador;
import PROYECTOPOKEDEX.Repositorio.EntrenadorRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntrenadorService {

    private final EntrenadorRepositorio repository;

    public EntrenadorService(EntrenadorRepositorio repository) {
        this.repository = repository;
    }

    public List<Entrenador> findAll() {
        return repository.findAll();
    }

    public Entrenador findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Entrenador save(Entrenador entrenador) {
        return repository.save(entrenador);
    }

    public Entrenador update(Long id, Entrenador entrenadorActualizado) {

        Entrenador entrenador = repository.findById(id).orElse(null);

        if (entrenador == null) {
            return null;
        }

        entrenador.setNombre(entrenadorActualizado.getNombre());
        entrenador.setEdad(entrenadorActualizado.getEdad());
        entrenador.setCiudad(entrenadorActualizado.getCiudad());

        return repository.save(entrenador);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

package PROYECTOPOKEDEX.Servicio;

import PROYECTOPOKEDEX.Entidades.Tipo;
import PROYECTOPOKEDEX.Repositorio.TipoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoService {

    private final TipoRepositorio repository;

    public TipoService(TipoRepositorio repository) {
        this.repository = repository;
    }

    public List<Tipo> findAll() {
        return repository.findAll();
    }

    public Tipo findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Tipo save(Tipo tipo) {
        return repository.save(tipo);
    }

    public Tipo update(Long id, Tipo tipoActualizado) {

        Tipo tipo = repository.findById(id).orElse(null);

        if (tipo == null) {
            return null;
        }

        tipo.setNombre(tipoActualizado.getNombre());
        tipo.setDescripcion(tipoActualizado.getDescripcion());

        return repository.save(tipo);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

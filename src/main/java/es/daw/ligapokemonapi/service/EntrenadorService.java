package es.daw.ligapokemonapi.service;


import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoDuplicadoException;
import es.daw.ligapokemonapi.exception.ConflictoException;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;

    public List<Entrenador> listar() {
        return entrenadorRepository.findAll();
    }

    public Entrenador buscarPorId(Long id) {
        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id " + id));
    }

    public List<Pokemon> listarPokemon(Long entrenadorId) {
        // Comprobamos que el entrenador existe: sin Pokémon (Hugo) = lista vacía; no existe = error
        buscarPorId(entrenadorId);
        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }

    @Transactional
    public Entrenador crear(Entrenador entrenador) {
        if (entrenadorRepository.existsByNombre(entrenador.getNombre())) {
            throw new RecursoDuplicadoException("Ya existe un entrenador con nombre " + entrenador.getNombre());
        }
        return entrenadorRepository.save(entrenador);
    }
    @Transactional
    public Entrenador actualizar(Long id, String nombre, String ciudad) {
        Entrenador entrenador = buscarPorId(id);
        if (!entrenador.getNombre().equals(nombre) && entrenadorRepository.existsByNombre(nombre)) {
            throw new RecursoDuplicadoException("Ya existe un entrenador con nombre " + nombre);
        }
        entrenador.setNombre(nombre);
        entrenador.setCiudad(ciudad);
        return entrenador; // @Transactional: los cambios se guardan solos
    }


    @Transactional
    public void eliminar(Long id) {
        Entrenador entrenador = buscarPorId(id);
        if (!pokemonRepository.findByEntrenadorId(id).isEmpty()) {
            throw new ConflictoException("No se puede borrar al entrenador " + id + ": tiene Pokémon asociados");
        }
        entrenadorRepository.delete(entrenador);
    }
}

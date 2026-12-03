package es.daw.ligapokemonapi.service;


import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}

package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }

    public List<Pokemon> listarPorEntrenador(Long entrenadorId) {
        // REGLAS DE NEGOCIO Y VALIDACIONES
        // 1. Comprobar que el id del entrenador existe
        if (!entrenadorRepository.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("No existe el Entrenador con id " + entrenadorId);
        }

        // 2. Obtener del repositorio los datos (la lista de pokemon filtrado por id de entrenador)
        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }

    @Transactional
    public Pokemon capturar(Pokemon pokemon, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId));
        pokemon.setEntrenador(entrenador);
        pokemon.setFechaCaptura(LocalDate.now());
        return pokemonRepository.save(pokemon);
    }

    @Transactional
    public Pokemon entrenar(Long id, String apodo, Integer nivel) {
        Pokemon pokemon = buscarPorId(id);
        pokemon.setApodo(apodo);
        pokemon.setNivel(nivel);
        return pokemonRepository.save(pokemon);
    }

    @Transactional
    public void liberar(Long id) {
        pokemonRepository.delete(buscarPorId(id));
    }
}

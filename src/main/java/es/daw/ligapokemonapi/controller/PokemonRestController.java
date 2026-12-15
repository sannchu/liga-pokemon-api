package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.PokemonRequest;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.dto.PokemonUpdateRequest;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonRestController {

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listar() {
        return ResponseEntity.ok(
                pokemonService.listar().stream().map(pokemonMapper::toDto).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(pokemonMapper.toDto(pokemonService.buscarPorId(id)));
    }

    // ------ Retos paso 3. Punto 2. Semántica mal pero funciona....
    // GET /api/v1/pokemon/entrenador/{id}
    @GetMapping("/entrenador/{id}")
    public ResponseEntity<List<PokemonResponse>> listarEntrenadorPorId(@PathVariable("id") Long id) {
        List<Pokemon> entidadesPokemon = pokemonService.listarPorEntrenador(id);
        List<PokemonResponse> respuesta = new ArrayList<>();

        entidadesPokemon.forEach(pokemon -> {
            respuesta.add(pokemonMapper.toDto(pokemon));
        });

        return ResponseEntity.ok(respuesta);
    }

    @PostMapping
    public ResponseEntity<PokemonResponse> capturar(@Valid @RequestBody PokemonRequest pokemonRequest) {
        // 1. Convertir el DTO PokemonRequest en Entity Pokemon
        Pokemon pokemon = pokemonMapper.toEntity(pokemonRequest);

        // 2. Capturar y me devuelve el objeto capturado
        Pokemon capturado = pokemonService.capturar(pokemon, pokemonRequest.entrenadorId());

        // 3. PENDIENTE EXPLICAR URI!!!!
        return ResponseEntity.ok(pokemonMapper.toDto(capturado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PokemonResponse> entrenar(@PathVariable Long id,
                                                    @Valid @RequestBody PokemonUpdateRequest request) {
        Pokemon actualizado = pokemonService.entrenar(id, request.apodo(), request.nivel());
        return ResponseEntity.ok(pokemonMapper.toDto(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> liberar(@PathVariable Long id) {
        pokemonService.liberar(id);
        return ResponseEntity.noContent().build();
    }





}

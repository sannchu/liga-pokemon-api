package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.*;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    //public ResponseEntity<List<Entrenador>> listar() {
    public ResponseEntity<List<EntrenadorResponse>> listar() {

        //entrenadorService.listar().forEach(entrenador -> {})
        // FORMA 1: IMPERATIVO
//        List<EntrenadorResponse> respuesta = new ArrayList<>();
//
//        for (Entrenador entrenador : entrenadorService.listar()) {
//            respuesta.add(entrenadorMapper.toDto(entrenador));
//        }
//        return ResponseEntity.ok(respuesta);


        // FORMA 2: DECLARATIVA O PROGRAMACIÓN FUNCIONAL
        List<EntrenadorResponse> respuesta = new ArrayList<>();
        entrenadorService.listar().forEach(entrenador -> {
            respuesta.add(entrenadorMapper.toDto(entrenador));
        });
        return ResponseEntity.ok(respuesta);

        // KK!!!! NO DEVUELVO DIRECTAMENTE LOS ENTITIES!!!!!
        //return ResponseEntity.ok(entrenadorService.listar());// ← devolvemos la entidad
    }

    // Reto 1: de momento, si no existe lanza la excepción y la API responde 500 (se arregla en el paso 5)
    @GetMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(entrenadorMapper.toDto(entrenadorService.buscarPorId(id)));
    }

    // Reto 2: subrecurso
    @GetMapping("/{id}/pokemon")
    public ResponseEntity<List<PokemonResponse>> listarPokemon(@PathVariable Long id) {
        return ResponseEntity.ok(
                entrenadorService.listarPokemon(id).stream().map(pokemonMapper::toDto).toList());
    }

    @PostMapping
    public ResponseEntity<EntrenadorResponse> crear(@Valid @RequestBody EntrenadorRequest request) {
        Entrenador creado = entrenadorService.crear(entrenadorMapper.toEntity(request));

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()  // .../api/v1/entrenadores
                .path("/{id}")
                .buildAndExpand(creado.getId())
                .toUri();

        return ResponseEntity.created(location).body(entrenadorMapper.toDto(creado));
    }
    @PutMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> actualizar(@PathVariable Long id,
                                                    @Valid @RequestBody EntrenadorUpdateRequest request) {
        Entrenador actualizado = entrenadorService.actualizar(id, request.nombre(), request.ciudad());
        return ResponseEntity.ok(entrenadorMapper.toDto(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        entrenadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    }
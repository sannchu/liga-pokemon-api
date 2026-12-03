package es.daw.ligapokemonapi.dto;

import java.time.LocalDate;

public record PokemonResponse(
        Long id,
        String especie,
        String apodo,
        Integer nivel,
        LocalDate fechaCaptura,
        String entrenador) {
}
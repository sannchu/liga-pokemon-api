package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PokemonRequest(

        @NotBlank(message = "La especie es obligatoria")
        @Size(max = 50, message = "La especie no puede superar los 50 caracteres")
        String especie,

        @Size(max = 50, message = "El apodo no puede superar los 50 caracteres")
        String apodo,

        @NotNull(message = "El nivel es obligatorio")
        @Min(value = 1, message = "El nivel mínimo es 1")
        @Max(value = 100, message = "El nivel máximo es 100")
        Integer nivel,

        @NotNull(message = "El entrenador es obligatorio")
        Long entrenadorId) {
}
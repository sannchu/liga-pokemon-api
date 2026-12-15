package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PokemonUpdateRequest(

        @Size(max = 50, message = "El apodo no puede superar los 50 caracteres")
        String apodo,

        @NotNull(message = "El nivel es obligatorio")
        @Min(value = 1, message = "El nivel mínimo es 1")
        @Max(value = 100, message = "El nivel máximo es 100")
        Integer nivel) {
}

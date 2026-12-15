package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EntrenadorUpdateRequest(
        @NotBlank
        @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
        String nombre,
        @NotBlank
        @Size(max = 50, message = "La ciudad no puede superar los 50 caracteres")
        String ciudad
) {
}

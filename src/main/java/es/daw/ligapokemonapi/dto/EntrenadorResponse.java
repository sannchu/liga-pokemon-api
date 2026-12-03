package es.daw.ligapokemonapi.dto;

public record EntrenadorResponse(
        Long id,
        String nombre,
        String ciudad,
        int numPokemon) {
}
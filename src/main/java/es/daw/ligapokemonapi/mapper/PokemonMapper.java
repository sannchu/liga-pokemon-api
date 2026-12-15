package es.daw.ligapokemonapi.mapper;

import es.daw.ligapokemonapi.dto.PokemonRequest;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Pokemon;
import org.springframework.stereotype.Component;

@Component
public class PokemonMapper {

    public PokemonResponse toDto(Pokemon pokemon) {
        return new PokemonResponse(
                pokemon.getId(),
                pokemon.getEspecie(),
                pokemon.getApodo(),
                pokemon.getNivel(),
                pokemon.getFechaCaptura(),
                pokemon.getEntrenador().getNombre());
    }

    public Pokemon toEntity(PokemonRequest request) {
        return Pokemon.builder()
                .especie(request.especie().trim().toLowerCase())
                .apodo(request.apodo())
                .nivel(request.nivel())
                .build();
    }
}

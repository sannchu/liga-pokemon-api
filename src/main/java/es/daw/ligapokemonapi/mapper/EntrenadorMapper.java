package es.daw.ligapokemonapi.mapper;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.stereotype.Component;

@Component
public class EntrenadorMapper {

    public EntrenadorResponse toDto(Entrenador entrenador) {
        return new EntrenadorResponse(
                entrenador.getId(),
                entrenador.getNombre(),
                entrenador.getCiudad(),
                entrenador.getPokemon().size());
    }
}
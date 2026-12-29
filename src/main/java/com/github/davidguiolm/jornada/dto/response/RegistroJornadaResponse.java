package com.github.davidguiolm.jornada.dto.response;

import com.github.davidguiolm.comunes.dto.response.RegistroEntidadResponse;

public record RegistroJornadaResponse(

		Integer id, String temporada, Integer numero

) implements RegistroEntidadResponse {
}

package com.github.davidguiolm.jornada.dto.request;

import com.github.davidguiolm.comunes.dto.request.BusquedaParametrizadaRequest;

import jakarta.validation.constraints.Min;

public record BusquedaJornadasParametrizadaRequest(

		String temporada,

		@Min(value = 1, message = "El número de jornada no puede ser 0 o negativo")
		Integer numero

) implements BusquedaParametrizadaRequest {
}

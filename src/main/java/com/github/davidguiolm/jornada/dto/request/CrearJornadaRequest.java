package com.github.davidguiolm.jornada.dto.request;

import com.github.davidguiolm.comunes.dto.request.CrearEntidadRequest;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CrearJornadaRequest(

		@NotBlank(message = "La temporada de la jornada no puede ser nula o vacía")
		String temporada,
		
		@NotNull(message = "El numero de jornada no puede ser nulo")
		@Min(value = 1, message = "El número de jornada no puede ser 0 o negativo")
		Integer numero
		
) implements CrearEntidadRequest {
}

package com.github.davidguiolm.liga.dto.request;

import com.github.davidguiolm.comunes.dto.request.CrearEntidadRequest;

import jakarta.validation.constraints.NotBlank;

public record CrearLigaRequest(
		
		@NotBlank(message = "El nombre no puede estar vacío")
		String nombre
		
) implements CrearEntidadRequest {}

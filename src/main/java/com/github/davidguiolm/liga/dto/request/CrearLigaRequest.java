package com.github.davidguiolm.liga.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CrearLigaRequest(
		
		@NotBlank(message = "El nombre no puede estar vacío")
		String nombre
		
) {}

package com.github.davidguiolm.liga.dto.request;

import com.github.davidguiolm.comunes.dto.request.BusquedaParametrizadaRequest;

public record BusquedaLigasParametrizadaRequest(
		
		String nombre
		
) implements BusquedaParametrizadaRequest {}

package com.github.davidguiolm.liga.mapper;

import org.springframework.stereotype.Component;

import com.github.davidguiolm.liga.dto.request.CrearLigaRequest;
import com.github.davidguiolm.liga.dto.response.RegistroLigaResponse;
import com.github.davidguiolm.liga.model.Liga;

@Component
public class LigaMapper {

	public RegistroLigaResponse entityToResponseDto(Liga entity) {
		return new RegistroLigaResponse(entity.getId(), entity.getNombre());
	}
	
	public Liga createRequestDtoToEntity(CrearLigaRequest request) {
		Liga entity = new Liga();
		entity.setNombre(request.nombre());
		return entity;
	}

}

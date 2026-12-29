package com.github.davidguiolm.jornada.mapper;

import com.github.davidguiolm.jornada.dto.request.CrearJornadaRequest;
import com.github.davidguiolm.jornada.dto.response.RegistroJornadaResponse;
import com.github.davidguiolm.jornada.model.Jornada;

public class JornadasMapper {

	public RegistroJornadaResponse entityToResponseDto(Jornada entity) {
		return new RegistroJornadaResponse(entity.getId(), entity.getTemporada(), entity.getNumero());
	}

	public Jornada createRequestDtoToEntity(CrearJornadaRequest request) {
		return new Jornada(request.temporada(), request.numero());
	}

}

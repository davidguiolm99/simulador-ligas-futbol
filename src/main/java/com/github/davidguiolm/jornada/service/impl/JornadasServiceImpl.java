package com.github.davidguiolm.jornada.service.impl;

import java.util.List;

import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.jornada.dto.request.BusquedaJornadasParametrizadaRequest;
import com.github.davidguiolm.jornada.dto.request.CrearJornadaRequest;
import com.github.davidguiolm.jornada.dto.response.RegistroJornadaResponse;
import com.github.davidguiolm.jornada.mapper.JornadasMapper;
import com.github.davidguiolm.jornada.model.Jornada;
import com.github.davidguiolm.jornada.repository.JornadasRepository;
import com.github.davidguiolm.jornada.service.JornadasService;

public class JornadasServiceImpl implements JornadasService {

	private JornadasRepository repository;
	private JornadasMapper mapper;

	public JornadasServiceImpl(JornadasRepository repository, JornadasMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public RegistroJornadaResponse consultarRegistroPorID(Integer idRegistro) {
		Jornada entity = repository.findById(idRegistro).orElseThrow(
				() -> new RegistroNoEncontradoException(String.format("No existe la jornada con id: %d", idRegistro)));
		return mapper.entityToResponseDto(entity);
	}

	@Override
	public List<RegistroJornadaResponse> consultarRegistrosPorParametros(BusquedaJornadasParametrizadaRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public RegistroJornadaResponse crearRegistro(CrearJornadaRequest request) {
		Jornada nuevaJornada = mapper.createRequestDtoToEntity(request);
		return mapper.entityToResponseDto(repository.save(nuevaJornada));
	}

	@Override
	public void eliminarRegistroPorId(Integer idRegistro) {
		Jornada entity = repository.findById(idRegistro).orElseThrow(
				() -> new RegistroNoEncontradoException(String.format("No existe la jornada con id: %d", idRegistro)));
		repository.deleteById(entity.getId());
	}

}

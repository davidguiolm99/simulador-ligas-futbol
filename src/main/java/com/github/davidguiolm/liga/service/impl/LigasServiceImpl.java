package com.github.davidguiolm.liga.service.impl;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.liga.dto.request.BusquedaLigasParametrizadaRequest;
import com.github.davidguiolm.liga.dto.request.CrearLigaRequest;
import com.github.davidguiolm.liga.dto.response.RegistroLigaResponse;
import com.github.davidguiolm.liga.mapper.LigaMapper;
import com.github.davidguiolm.liga.model.Liga;
import com.github.davidguiolm.liga.repository.LigasRepository;
import com.github.davidguiolm.liga.service.LigasService;

@Service
public class LigasServiceImpl implements LigasService {

	private LigasRepository repository;
	private LigaMapper mapper;

	public LigasServiceImpl(LigasRepository repository, LigaMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public RegistroLigaResponse consultarRegistroPorID(Integer idRegistro) {
		Liga entity = repository.findById(idRegistro).orElseThrow(
				() -> new RegistroNoEncontradoException(String.format("No existe la liga con id: %d", idRegistro)));
		return mapper.entityToResponseDto(entity);
	}

	@Override
	public List<RegistroLigaResponse> consultarRegistrosPorParametros(BusquedaLigasParametrizadaRequest request) {
		String nombre = request.nombre();
		List<Liga> entidades;
		if (Objects.nonNull(nombre) && !nombre.isBlank()) {
			entidades = repository.findByNombre(nombre);
		} else {
			entidades = repository.findAll();
		}
		return entidades.stream().map(liga -> mapper.entityToResponseDto(liga)).collect(Collectors.toList());
	}

	@Override
	public RegistroLigaResponse crearRegistro(CrearLigaRequest request) {
		Liga nuevaLiga = mapper.createRequestDtoToEntity(request);
		return mapper.entityToResponseDto(repository.save(nuevaLiga));
	}

	@Override
	public void eliminarRegistroPorId(Integer idRegistro) {
		Liga entity = repository.findById(idRegistro).orElseThrow(
				() -> new RegistroNoEncontradoException(String.format("No existe la liga con id: %d", idRegistro)));
		repository.deleteById(entity.getId());
	}

}

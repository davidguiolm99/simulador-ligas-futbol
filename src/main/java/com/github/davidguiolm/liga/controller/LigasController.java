package com.github.davidguiolm.liga.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.davidguiolm.comunes.controller.CrudController;
import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.liga.dto.request.BusquedaLigasParametrizadaRequest;
import com.github.davidguiolm.liga.dto.request.CrearLigaRequest;
import com.github.davidguiolm.liga.dto.response.RegistroLigaResponse;
import com.github.davidguiolm.liga.service.LigasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/ligas")
public class LigasController
		implements CrudController<Integer, RegistroLigaResponse, BusquedaLigasParametrizadaRequest, CrearLigaRequest> {

	private LigasService service;

	public LigasController(LigasService service) {
		this.service = service;
	}

	@Override
	public ResponseEntity<RegistroLigaResponse> consultarPorId(Integer id) throws RegistroNoEncontradoException {
		return ResponseEntity.ok(service.consultarRegistroPorID(id));
	}

	@Override
	public ResponseEntity<List<RegistroLigaResponse>> consultarPorParametros(
			@Valid BusquedaLigasParametrizadaRequest request) {
		return ResponseEntity.ok(service.consultarRegistrosPorParametros(request));
	}

	@Override
	public ResponseEntity<RegistroLigaResponse> crear(@Valid CrearLigaRequest request) {
		return ResponseEntity.ok(service.crearRegistro(request));
	}

	@Override
	public ResponseEntity<Void> eliminarPorId(Integer id) throws RegistroNoEncontradoException {
		service.eliminarRegistroPorId(id);
		return ResponseEntity.noContent().build();
	}

}

package com.github.davidguiolm.jornada.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.davidguiolm.comunes.controller.CrudController;
import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.jornada.dto.request.BusquedaJornadasParametrizadaRequest;
import com.github.davidguiolm.jornada.dto.request.CrearJornadaRequest;
import com.github.davidguiolm.jornada.dto.response.RegistroJornadaResponse;
import com.github.davidguiolm.jornada.service.JornadasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/jornadas")
public class JornadasController implements
		CrudController<Integer, RegistroJornadaResponse, BusquedaJornadasParametrizadaRequest, CrearJornadaRequest> {

	private JornadasService service;

	public JornadasController(JornadasService service) {
		this.service = service;
	}

	@Override
	public ResponseEntity<RegistroJornadaResponse> consultarPorId(Integer id) throws RegistroNoEncontradoException {
		return ResponseEntity.ok(service.consultarRegistroPorID(id));
	}

	@Override
	public ResponseEntity<List<RegistroJornadaResponse>> consultarPorParametros(
			@Valid BusquedaJornadasParametrizadaRequest request) {
		return ResponseEntity.ok(service.consultarRegistrosPorParametros(request));
	}

	@Override
	public ResponseEntity<RegistroJornadaResponse> crear(@Valid CrearJornadaRequest request) {
		return ResponseEntity.ok(service.crearRegistro(request));
	}

	@Override
	public ResponseEntity<Void> eliminarPorId(Integer id) throws RegistroNoEncontradoException {
		service.eliminarRegistroPorId(id);
		return ResponseEntity.noContent().build();
	}

}

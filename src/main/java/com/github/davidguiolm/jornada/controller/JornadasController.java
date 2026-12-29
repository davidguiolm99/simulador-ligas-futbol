package com.github.davidguiolm.jornada.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.jornada.dto.request.BusquedaJornadasParametrizadaRequest;
import com.github.davidguiolm.jornada.dto.request.CrearJornadaRequest;
import com.github.davidguiolm.jornada.dto.response.RegistroJornadaResponse;
import com.github.davidguiolm.jornada.service.JornadasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/jornadas")
public class JornadasController {
	
	private JornadasService service;

	public JornadasController(JornadasService service) {
		this.service = service;
	}

	@GetMapping("/{id}")
	public ResponseEntity<RegistroJornadaResponse> consultarLigaPorId(@PathVariable(name = "id") Integer idJornada)
			throws RegistroNoEncontradoException {
		return ResponseEntity.ok(service.consultarRegistroPorID(idJornada));
	}

	@GetMapping
	public ResponseEntity<List<RegistroJornadaResponse>> consultarLigaPorParametros(
			@ModelAttribute BusquedaJornadasParametrizadaRequest request) {
		return ResponseEntity.ok(service.consultarRegistrosPorParametros(request));
	}

	@PostMapping
	public ResponseEntity<RegistroJornadaResponse> crearLiga(@RequestBody @Valid CrearJornadaRequest request) {
		return ResponseEntity.ok(service.crearRegistro(request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarLigaPorId(@PathVariable(name = "id") Integer idJornada)
			throws RegistroNoEncontradoException {
		service.eliminarRegistroPorId(idJornada);
		return ResponseEntity.noContent().build();
	}

}

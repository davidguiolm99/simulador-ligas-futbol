package com.github.davidguiolm.liga.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.liga.dto.request.CrearLigaRequest;
import com.github.davidguiolm.liga.dto.response.RegistroLigaResponse;
import com.github.davidguiolm.liga.service.LigasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/ligas")
public class LigasController {

	private LigasService service;

	public LigasController(LigasService service) {
		this.service = service;
	}

	@GetMapping("/{id}")
	public ResponseEntity<RegistroLigaResponse> consultarLigaPorId(@PathVariable(name = "id") Integer idLiga)
			throws RegistroNoEncontradoException {
		return ResponseEntity.ok(service.consultarLigaPorId(idLiga));
	}

	@GetMapping
	public ResponseEntity<List<RegistroLigaResponse>> consultarLigaPorParametros(
			@RequestParam(name = "nombre", required = false) String nombre) {
		return ResponseEntity.ok(service.consultarLigasPorParametros(nombre));
	}

	@PostMapping
	public ResponseEntity<RegistroLigaResponse> crearLiga(@RequestBody @Valid CrearLigaRequest request) {
		return ResponseEntity.ok(service.crearLiga(request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarLigaPorId(@PathVariable(name = "id") Integer idLiga)
			throws RegistroNoEncontradoException {
		service.eliminarLigaPorId(idLiga);
		return ResponseEntity.noContent().build();
	}

}

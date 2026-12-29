package com.github.davidguiolm.comunes.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.github.davidguiolm.comunes.dto.request.BusquedaParametrizadaRequest;
import com.github.davidguiolm.comunes.dto.request.CrearEntidadRequest;
import com.github.davidguiolm.comunes.dto.response.RegistroEntidadResponse;
import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;

import jakarta.validation.Valid;

public interface CrudController<ID, RESPONSE extends RegistroEntidadResponse, PETICION_BUSQUEDA extends BusquedaParametrizadaRequest, PETICION_CREAR extends CrearEntidadRequest> {

	@GetMapping("/{id}")
	ResponseEntity<RESPONSE> consultarPorId(@PathVariable(name = "id") ID id) throws RegistroNoEncontradoException;

	@GetMapping
	ResponseEntity<List<RESPONSE>> consultarPorParametros(@ModelAttribute @Valid PETICION_BUSQUEDA request);

	@PostMapping
	ResponseEntity<RESPONSE> crear(@RequestBody @Valid PETICION_CREAR request);

	@DeleteMapping("/{id}")
	ResponseEntity<Void> eliminarPorId(@PathVariable(name = "id") ID id) throws RegistroNoEncontradoException;

}

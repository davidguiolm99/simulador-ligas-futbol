package com.github.davidguiolm.comunes.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.github.davidguiolm.comunes.dto.request.BusquedaParametrizadaRequest;
import com.github.davidguiolm.comunes.dto.request.CrearEntidadRequest;
import com.github.davidguiolm.comunes.dto.response.RegistroEntidadResponse;

public interface CrudController<ID, E extends RegistroEntidadResponse, BR extends BusquedaParametrizadaRequest, CR extends CrearEntidadRequest> {

	public ResponseEntity<E> consultarPorId(ID id);

	public ResponseEntity<List<E>> consultarPorParametros(BR request);

	public ResponseEntity<E> crear(CR request);

	public ResponseEntity<Void> eliminarPorId(ID id);

}

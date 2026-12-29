package com.github.davidguiolm.comunes.service;

import java.util.List;

import com.github.davidguiolm.comunes.dto.request.BusquedaParametrizadaRequest;
import com.github.davidguiolm.comunes.dto.request.CrearEntidadRequest;
import com.github.davidguiolm.comunes.dto.response.RegistroEntidadResponse;

public interface CrudService<ID, RESPONSE extends RegistroEntidadResponse, PETICION_BUSQUEDA extends BusquedaParametrizadaRequest, PETICION_CREAR extends CrearEntidadRequest> {

	RESPONSE consultarRegistroPorID(ID idRegistro);

	List<RESPONSE> consultarRegistrosPorParametros(PETICION_BUSQUEDA request);

	RESPONSE crearRegistro(PETICION_CREAR request);

	void eliminarRegistroPorId(ID idRegistro);

}

package com.github.davidguiolm.comunes.service;

import java.util.List;

import com.github.davidguiolm.comunes.dto.request.BusquedaParametrizadaRequest;
import com.github.davidguiolm.comunes.dto.request.CrearEntidadRequest;
import com.github.davidguiolm.comunes.dto.response.RegistroEntidadResponse;

public interface CrudService<ID, E extends RegistroEntidadResponse, BR extends BusquedaParametrizadaRequest, CR extends CrearEntidadRequest> {

	public E consultarRegistroPorID(ID idRegistro);

	public List<E> consultarRegistrosPorParametros(BR request);

	public E crearRegistro(CR request);

	public void eliminarRegistroPorId(ID idRegistro);

}

package com.github.davidguiolm.jornada.service;

import com.github.davidguiolm.comunes.service.CrudService;
import com.github.davidguiolm.jornada.dto.request.BusquedaJornadasParametrizadaRequest;
import com.github.davidguiolm.jornada.dto.request.CrearJornadaRequest;
import com.github.davidguiolm.jornada.dto.response.RegistroJornadaResponse;

public interface JornadasService extends
		CrudService<Integer, RegistroJornadaResponse, BusquedaJornadasParametrizadaRequest, CrearJornadaRequest> {

}

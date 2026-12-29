package com.github.davidguiolm.liga.service;

import com.github.davidguiolm.comunes.service.CrudService;
import com.github.davidguiolm.liga.dto.request.BusquedaLigasParametrizadaRequest;
import com.github.davidguiolm.liga.dto.request.CrearLigaRequest;
import com.github.davidguiolm.liga.dto.response.RegistroLigaResponse;

public interface LigasService
		extends CrudService<Integer, RegistroLigaResponse, BusquedaLigasParametrizadaRequest, CrearLigaRequest> {

}

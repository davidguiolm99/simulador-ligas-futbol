package com.github.davidguiolm.liga.service;

import java.util.List;

import com.github.davidguiolm.comunes.exception.RegistroNoEncontradoException;
import com.github.davidguiolm.liga.dto.request.CrearLigaRequest;
import com.github.davidguiolm.liga.dto.response.RegistroLigaResponse;

public interface LigasService {
	
	public RegistroLigaResponse consultarLigaPorId(Integer idLiga) throws RegistroNoEncontradoException;
	public List<RegistroLigaResponse> consultarLigasPorParametros(String nombre);
	public RegistroLigaResponse crearLiga(CrearLigaRequest request);
	public void eliminarLigaPorId(Integer idLiga) throws RegistroNoEncontradoException;

}

package com.github.davidguiolm.liga.dto.response;

import com.github.davidguiolm.comunes.dto.response.RegistroEntidadResponse;

public record RegistroLigaResponse(Integer id, String nombre) implements RegistroEntidadResponse{

}

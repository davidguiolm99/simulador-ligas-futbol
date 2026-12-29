package com.github.davidguiolm.jornada.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "jornadas")
public class Jornada {
	
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "temporada")
	private String temporada;
	
	@Column(name = "numero")
	private Integer numero;
	
	public Jornada() {
	}
	
	public Jornada(String temporada, Integer numero) {
		setTemporada(temporada);
		setNumero(numero);
	}

	public Integer getId() {
		return id;
	}

	public String getTemporada() {
		return temporada;
	}
	
	private void setTemporada(String temporada) {
		this.temporada = temporada;
	}

	public Integer getNumero() {
		return numero;
	}
	
	private void setNumero(Integer numero) {
		if(numero <= 0) throw new IllegalArgumentException("El número de jornada no puede ser 0 o negativo");
		this.numero = numero;
	}

}

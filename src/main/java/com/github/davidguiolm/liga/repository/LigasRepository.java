package com.github.davidguiolm.liga.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.davidguiolm.liga.model.Liga;

public interface LigasRepository extends JpaRepository<Liga, Integer> {
	
	public List<Liga> findByNombre(String nombre);

}

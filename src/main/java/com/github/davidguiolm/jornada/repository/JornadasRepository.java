package com.github.davidguiolm.jornada.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.davidguiolm.jornada.model.Jornada;

public interface JornadasRepository extends JpaRepository<Jornada, Integer> {

}

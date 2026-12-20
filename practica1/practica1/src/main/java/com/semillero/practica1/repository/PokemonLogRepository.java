package com.semillero.practica1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.semillero.practica1.entity.PokemonLog;

@Repository("pokemonLogRepository")
public interface PokemonLogRepository extends JpaRepository<PokemonLog, Long>{

}

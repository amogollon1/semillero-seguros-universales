package com.semillero.practica1.repository;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@Repository
@HttpExchange("/api/v2")
public interface PokemonRepository{
	
	@GetExchange("/pokemon/{name}")
	String getPokemonJsonByName(@PathVariable("name") String name);
}

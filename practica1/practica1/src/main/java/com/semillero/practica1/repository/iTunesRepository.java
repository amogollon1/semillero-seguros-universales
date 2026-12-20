package com.semillero.practica1.repository;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@Repository
@HttpExchange("/search?term=")
public interface iTunesRepository {
	
	@GetExchange("{term}")
	String getITunesJsonByTermn(@PathVariable("term") String term);
}
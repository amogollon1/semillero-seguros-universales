package com.semillero.practica1.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.semillero.practica1.dto.PokemonDTO;
import com.semillero.practica1.repository.PokemonRepository;

@RestController
@RequestMapping("/pokemon")
public class PokemonService {

	private PokemonRepository pr;
	private PokemonLogService pLs;
	
	public PokemonService(PokemonRepository pr, PokemonLogService pLs) {
		this.pr = pr;
		this.pLs = pLs;
	}
	
	@GetMapping("/find")
	public ResponseEntity<PokemonDTO> findPokemonByName(@RequestParam("name") String nombre){
		String jsonCompleto = pr.getPokemonJsonByName(nombre.toLowerCase());
        PokemonDTO pokemon = pLs.GuardarLogPokemon(nombre, jsonCompleto);
        return ResponseEntity.ok(pokemon);
	}
}
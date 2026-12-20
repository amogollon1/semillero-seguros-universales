package com.semillero.practica1.service;

import com.semillero.practica1.dto.PokemonDTO;
import com.semillero.practica1.entity.PokemonLog;
import com.semillero.practica1.repository.PokemonLogRepository;

import tools.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class PokemonLogService {

    private final PokemonLogRepository pLr;
    private final ObjectMapper objectMapper;
    
    public PokemonLogService(PokemonLogRepository pLr, ObjectMapper objectMapper) {
    	this.pLr = pLr;
    	this.objectMapper = objectMapper;
    }

    public PokemonDTO GuardarLogPokemon(String nombre, String jsonCompleto) {

        	PokemonDTO dto = objectMapper.readValue(jsonCompleto, PokemonDTO.class);
        	PokemonLog log = new PokemonLog();
        	
            log.setFechaConsulta(LocalDate.now());
            log.setFechaYHoraConsulta(LocalDateTime.now());
            log.setUrlConsultada("https://pokeapi.co/api/v2/pokemon/" + nombre.toLowerCase().trim());
            log.setRespuestaJson(jsonCompleto);
            log.setIdPokemon(dto.getId());
            log.setNombrePokemon(dto.getNombre());
            log.setAltura(dto.getAltura());
            log.setPeso(dto.getPeso());
            
            if (dto.getTipos() != null) {
                log.setTipos(String.join(",", dto.getTipos()));
            }
            
            log.setRutaImagen(dto.getImagen());
            
            pLr.save(log);
            
            return dto;            
    }
}
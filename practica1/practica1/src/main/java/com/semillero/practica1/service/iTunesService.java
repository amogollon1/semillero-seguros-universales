package com.semillero.practica1.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.semillero.practica1.dto.iTunesResponseDTO;
import com.semillero.practica1.entity.iTunesLog;
import com.semillero.practica1.repository.iTunesRepository;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/itunes/find")
public class iTunesService {

	private iTunesRepository ir;
	private iTunesLogService iLs;
	private iTunesResultService iRs;
	
	public iTunesService(iTunesRepository ir, iTunesLogService iLs, iTunesResultService iRs) {
		this.ir = ir;
		this.iLs = iLs;
		this.iRs = iRs;
	}
	
	@GetMapping("/search")
	public ResponseEntity<iTunesResponseDTO> buscar(@RequestParam("text") String text){
		String jsonCompleto = ir.getITunesJsonByTermn(text.toLowerCase());
		
		iTunesResponseDTO response = new ObjectMapper().readValue(jsonCompleto, iTunesResponseDTO.class);
		
		iTunesLog log = iLs.guardarLog(text, jsonCompleto);
		
		iRs.guardarResults(response.getResults(), log);
		
		return ResponseEntity.ok(response);
	}
}
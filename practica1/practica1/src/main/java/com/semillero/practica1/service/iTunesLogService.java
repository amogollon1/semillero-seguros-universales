package com.semillero.practica1.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.semillero.practica1.entity.iTunesLog;
import com.semillero.practica1.repository.iTunesLogRepository;

@Service
public class iTunesLogService {
	
	private iTunesLogRepository iTr;
	
	public iTunesLogService(iTunesLogRepository iTr) {
		this.iTr = iTr;
	}

	public iTunesLog guardarLog(String text, String jsonCompleto) {
			
			iTunesLog log = new iTunesLog();
			
			log.setFechaConsulta(LocalDate.now());
			log.setFechaYHoraConsulta(LocalDateTime.now());
			
			String url = "https://itunes.apple.com/search?term=" + URLEncoder.encode(text, StandardCharsets.UTF_8);
			log.setUrlConsultada(url);
			log.setRespuestaJson(jsonCompleto);

			return iTr.save(log);
	}
}

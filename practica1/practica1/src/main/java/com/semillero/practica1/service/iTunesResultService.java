package com.semillero.practica1.service;

import java.time.ZoneOffset;
import java.util.List;

import org.springframework.stereotype.Service;

import com.semillero.practica1.dto.iTunesResultDTO;
import com.semillero.practica1.entity.iTunesLog;
import com.semillero.practica1.entity.iTunesResult;
import com.semillero.practica1.repository.iTunesResultRepository;

@Service
public class iTunesResultService {
	
	private iTunesResultRepository iTr;
	
	public iTunesResultService(iTunesResultRepository iTr) {
		this.iTr = iTr;
	}
	
	public void guardarResults(List<iTunesResultDTO> results, iTunesLog log) {
		
		for(iTunesResultDTO dto : results) {
			 iTunesResult result = new iTunesResult();

				 result.setWrapperType(dto.getWrapperType());
				 result.setArtistName(dto.getArtistName());
				 result.setTrackName(dto.getTrackName());
				 result.setLongDescription(dto.getLongDescription());

	            if (dto.getReleaseDate() != null) {
	            	result.setReleaseDate(
	            			dto.getReleaseDate()
	            			.withOffsetSameInstant(ZoneOffset.UTC)
	            			.toLocalDateTime());
	            }
	            
	            result.setiTunesLog(log);
	            iTr.save(result);
		}

	}
}

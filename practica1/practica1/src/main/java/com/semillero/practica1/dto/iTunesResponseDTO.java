package com.semillero.practica1.dto;

import java.io.Serializable;
import java.util.List;

public class iTunesResponseDTO implements Serializable{

	private static final long serialVersionUID = -1282605983429413919L;
	
	private Integer resultCount;
	private List<iTunesResultDTO> results;
	
	public Integer getResultCount() {
		return resultCount;
	}
	public void setResultCount(Integer resultCount) {
		this.resultCount = resultCount;
	}
	public List<iTunesResultDTO> getResults() {
		return results;
	}
	public void setResults(List<iTunesResultDTO> results) {
		this.results = results;
	}
}
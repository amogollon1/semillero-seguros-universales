package com.semillero.practica1.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;

public class iTunesResultDTO implements Serializable{

	private static final long serialVersionUID = 7757120927748508139L;
	
	private String wrapperType;
	private String artistName;
	private String trackName;
	private String longDescription;
	private OffsetDateTime releaseDate;
	
	public String getWrapperType() {
		return wrapperType;
	}
	public void setWrapperType(String wrapperType) {
		this.wrapperType = wrapperType;
	}
	public String getArtistName() {
		return artistName;
	}
	public void setArtistName(String artistName) {
		this.artistName = artistName;
	}
	public String getTrackName() {
		return trackName;
	}
	public void setTrackName(String trackName) {
		this.trackName = trackName;
	}
	public String getLongDescription() {
		return longDescription;
	}
	public void setLongDescription(String longDescription) {
		this.longDescription = longDescription;
	}
	public OffsetDateTime getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(OffsetDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}
}

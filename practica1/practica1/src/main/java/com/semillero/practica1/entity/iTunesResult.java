package com.semillero.practica1.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="ITUNES_RESULT")
public class iTunesResult implements Serializable{

	private static final long serialVersionUID = 2839862200928098443L;

	@SequenceGenerator(
			name = "iTunesResult_sq",
			sequenceName = "seq_itunes_results",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "iTunesResult_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "ID_ITUNES_LOG", referencedColumnName = "ID")
	private iTunesLog iTunesLog;
	
	@Column(name="WRAPPER_TYPE")
	private String wrapperType;
	
	@Column(name="ARTIST_NAME")
	private String artistName;
	
	@Column(name="TRACK_NAME")
	private String trackName;
	
	@Lob
	@Column(name="LONG_DESCRIPTION")
	private String longDescription;
	
	@Column(name="RELEASE_DATE")
	private LocalDateTime releaseDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public iTunesLog getiTunesLog() {
		return iTunesLog;
	}

	public void setiTunesLog(iTunesLog iTunesLog) {
		this.iTunesLog = iTunesLog;
	}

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

	public LocalDateTime getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(LocalDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}
}

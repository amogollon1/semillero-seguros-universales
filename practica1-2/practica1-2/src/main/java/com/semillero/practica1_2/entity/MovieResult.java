package com.semillero.practica1_2.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="MOVIE_RESULT")
public class MovieResult implements Serializable{

	private static final long serialVersionUID = -5054628291524447286L;

	@SequenceGenerator(
			name = "movieResult_sq",
			sequenceName = "seq_movie_result",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "movieResult_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "ID_MOVIE_LOG", referencedColumnName = "ID")
	private MovieLog movieLog;
	
	@Column(name="ID_PELICULA")
	private Integer idPelicula;
	
	@Column(name="TITULO")
	private String titulo;
	
	@Column(name="FECHA_ESTRENO")
	private LocalDate fechaEstreno;
	
	@Column(name="POPULARIDAD")
	private Double popularidad;
	
	@Column(name="IDIOMA")
	private String idioma;
	
	@Column(name="POSTER")
	private String poster;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MovieLog getMovieLog() {
		return movieLog;
	}

	public void setMovieLog(MovieLog movieLog) {
		this.movieLog = movieLog;
	}

	public Integer getIdPelicula() {
		return idPelicula;
	}

	public void setIdPelicula(Integer idPelicula) {
		this.idPelicula = idPelicula;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getFechaEstreno() {
		return fechaEstreno;
	}

	public void setFechaEstreno(LocalDate fechaEstreno) {
		this.fechaEstreno = fechaEstreno;
	}

	public Double getPopularidad() {
		return popularidad;
	}

	public void setPopularidad(Double popularidad) {
		this.popularidad = popularidad;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public String getPoster() {
		return poster;
	}

	public void setPoster(String poster) {
		this.poster = poster;
	}
}

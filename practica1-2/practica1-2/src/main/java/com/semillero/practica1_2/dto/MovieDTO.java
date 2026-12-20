package com.semillero.practica1_2.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class MovieDTO implements Serializable{

	private static final long serialVersionUID = -2215382678822753138L;

	private Integer id;
	private String titulo;
	private LocalDate fechaEstreno;
	private Double popularidad;
	private String idiomaOriginal;
	private String poster;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
	public String getIdiomaOriginal() {
		return idiomaOriginal;
	}
	public void setIdiomaOriginal(String idiomaOriginal) {
		this.idiomaOriginal = idiomaOriginal;
	}
	public String getPoster() {
		return poster;
	}
	public void setPoster(String poster) {
		this.poster = poster;
	}
}

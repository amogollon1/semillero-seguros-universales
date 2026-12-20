package com.semillero.practica1_2.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="MOVIE_LOG")
public class MovieLog implements Serializable{

	private static final long serialVersionUID = -6933582624273487371L;

	@SequenceGenerator(
			name = "movieLog_sq",
			sequenceName = "seq_movie_log",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "movieLog_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	@Column(name="FECHA_CONSULTA", nullable = false)
	private LocalDateTime fechaConsulta = LocalDateTime.now();
	
	@Column(name="URL_CONSULTADA")
	private String urlConsultada;
	
	@Lob
	@Column(name="RESPUESTA_JSON")
	private String respuestaJson;

	@OneToMany(mappedBy = "iTunesLog")
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(LocalDateTime fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public String getUrlConsultada() {
		return urlConsultada;
	}

	public void setUrlConsultada(String urlConsultada) {
		this.urlConsultada = urlConsultada;
	}

	public String getRespuestaJson() {
		return respuestaJson;
	}

	public void setRespuestaJson(String respuestaJson) {
		this.respuestaJson = respuestaJson;
	}
}

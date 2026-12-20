package com.semillero.practica1.entity;

import java.io.Serializable;
import java.time.LocalDate;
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
@Table(name="ITUNES_LOG")
public class iTunesLog implements Serializable{

	private static final long serialVersionUID = 319273232956648980L;

	@SequenceGenerator(
			name = "iTunesLog_sq",
			sequenceName = "seq_itunes_logs",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "iTunesLog_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	@Column(name="FECHA_CONSULTA", nullable = false)
	private LocalDate fechaConsulta;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	@Column(name="FECHA_Y_HORA_CONSULTA", nullable = false)
	private LocalDateTime fechaYHoraConsulta = LocalDateTime.now();
	
	@Column(name="URL_CONSULTADA")
	private String urlConsultada;
	
	@Lob //para clob
	@Column(name="RESPUESTA_JSON")
	private String respuestaJson;

	@OneToMany(mappedBy = "iTunesLog")
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(LocalDate fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public LocalDateTime getFechaYHoraConsulta() {
		return fechaYHoraConsulta;
	}

	public void setFechaYHoraConsulta(LocalDateTime fechaYHoraConsulta) {
		this.fechaYHoraConsulta = fechaYHoraConsulta;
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

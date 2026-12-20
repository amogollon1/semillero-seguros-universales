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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="POKEMON_LOG")
public class PokemonLog implements Serializable{

	private static final long serialVersionUID = -6957141862984973234L;
	
	@SequenceGenerator(
			name = "pokemon_sq",
			sequenceName = "seq_pokemon_log",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "pokemon_sq"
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
	
	@Column(name = "ID_POKEMON")
    private Long idPokemon;

    @Column(name = "NOMBRE_POKEMON")
    private String nombrePokemon;

    @Column(name="ALTURA")
    private Double altura;
    
    @Column(name="PESO")
    private Double peso;

    @Column(name="TIPOS")
    private String tipos;

    @Column(name = "RUTA_IMAGEN")
    private String rutaImagen;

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

	public Long getIdPokemon() {
		return idPokemon;
	}

	public void setIdPokemon(Long idPokemon) {
		this.idPokemon = idPokemon;
	}

	public String getNombrePokemon() {
		return nombrePokemon;
	}

	public void setNombrePokemon(String nombrePokemon) {
		this.nombrePokemon = nombrePokemon;
	}

	public Double getAltura() {
		return altura;
	}

	public void setAltura(Double altura) {
		this.altura = altura;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public String getTipos() {
		return tipos;
	}

	public void setTipos(String tipos) {
		this.tipos = tipos;
	}

	public String getRutaImagen() {
		return rutaImagen;
	}

	public void setRutaImagen(String rutaImagen) {
		this.rutaImagen = rutaImagen;
	}
}

package com.example.demo2.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="TRABAJADOR")
public class Trabajador implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@SequenceGenerator(
			name = "trabajador_sq",
			sequenceName = "SEQ_TRABAJADOR",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "trabajador_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@Column(name="NOMBRE")
	private String nombre;
	
	@Column(name="ESPECIALIDAD")
	private String especialidad;
	
	/*@ManyToOne
	@JoinColumn(name = "NUMERO_SERVICIO", referencedColumnName = "NUMERO_SERVICIO")
	private Servicio servicio;*/

	@ManyToMany
	@JoinTable(
			name = "REPARACION",
			joinColumns = @JoinColumn(name = "ID_TRABAJADOR"),
			inverseJoinColumns = @JoinColumn(name = "NUMERO_SERVICIO")
			)
	private List<Servicio> servicios;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
/*
	public Servicio getServicio() {
		return servicio;
	}

	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}*/

	public List<Servicio> getServicio() {
		return servicios;
	}

	public void setServicio(List<Servicio> servicios) {
		this.servicios = servicios;
	}
}
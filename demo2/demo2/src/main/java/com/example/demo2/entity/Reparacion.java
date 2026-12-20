package com.example.demo2.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="REPARACION")
public class Reparacion implements Serializable{

	private static final long serialVersionUID = 9045947549255161440L;

	@Id
	@Column(name="ID")
	private Long id;
	
	@Column(name="DESCRIPCION")
	private String descripcion;
	
	@ManyToOne
	@JoinColumn(name = "ID_TRABAJADOR", referencedColumnName = "ID", nullable = false)
	private Trabajador trabajador;
	
	@ManyToOne
	@JoinColumn(name = "NUMERO_SERVICIO", referencedColumnName = "NUMERO_SERVICIO", nullable = false)
	private Servicio servicio_r;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Trabajador getTrabajador() {
		return trabajador;
	}

	public void setTrabajador(Trabajador trabajador) {
		this.trabajador = trabajador;
	}

	public Servicio getServicio() {
		return servicio_r;
	}

	public void setServicio(Servicio servicio) {
		this.servicio_r = servicio;
	}
}
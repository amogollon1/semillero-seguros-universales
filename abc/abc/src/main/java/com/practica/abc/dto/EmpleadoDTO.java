package com.practica.abc.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class EmpleadoDTO implements Serializable{

	private static final long serialVersionUID = -5777672382350398439L;

	private Long id;
	private String nombre;
	private BigDecimal salarioBase;
	private BigDecimal bono;
	private Long departamentoId;

	public EmpleadoDTO(Long id, String nombre, BigDecimal salarioBase, BigDecimal bono, Long departamentoId) {
		this.id = id;
		this.nombre = nombre;
		this.salarioBase = salarioBase;
		this.bono = bono;
		this.departamentoId = departamentoId;
	}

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

	public BigDecimal getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(BigDecimal salarioBase) {
		this.salarioBase = salarioBase;
	}

	public BigDecimal getBono() {
		return bono;
	}

	public void setBono(BigDecimal bono) {
		this.bono = bono;
	}

	public Long getDepartamentoId() {
		return departamentoId;
	}

	public void setDepartamentoId(Long departamentoId) {
		this.departamentoId = departamentoId;
	}
}

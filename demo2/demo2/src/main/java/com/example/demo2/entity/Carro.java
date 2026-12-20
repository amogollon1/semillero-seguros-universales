package com.example.demo2.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="CARRO")
public class Carro implements Serializable{

	private static final long serialVersionUID = 2359658757374536825L;
	
	@Id
	@Column(name="PLACA")
	private String placa;
	
	@ManyToOne
	//@JsonBackReference
	@JoinColumn(name="ID_USUARIO", referencedColumnName="ID", nullable=false)
	private Usuario usuario;
	
	/*@Column(name="ID_USUARIO")
	private Long id_usuario;*/
	
	@Column(name="MARCA")
	private String marca;

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}
/*
	public Long getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(Long id_usuario) {
		this.id_usuario = id_usuario;
	}*/
}

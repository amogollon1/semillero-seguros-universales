package com.example.demo2.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="FACTURA")
public class Factura implements Serializable{

	private static final long serialVersionUID = -4247360306589567610L;
	
	@SequenceGenerator(
			name = "factura_sq",
			sequenceName = "SEQ_FACTURA",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "factura_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JsonBackReference
	@JoinColumn(name="NUMERO_SERVICIO", referencedColumnName="NUMERO_SERVICIO", nullable=false)
	private Servicio servicio;
	
	@Column(name="MONTO")
	private BigDecimal monto;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
	@Column(name="FECHA_PAGO")
	private LocalDate fechaPago;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Servicio getServicio() {
		return servicio;
	}

	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}

	public BigDecimal getMonto() {
		return monto;
	}

	public void setMonto(BigDecimal monto) {
		this.monto = monto;
	}

	public LocalDate getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDate fechaPago) {
		this.fechaPago = fechaPago;
	}
}
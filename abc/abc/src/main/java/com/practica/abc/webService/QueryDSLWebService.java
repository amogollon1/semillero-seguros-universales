package com.practica.abc.webService;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practica.abc.entity.Empleado;
import com.practica.abc.repository.EmpleadoRepository;
import com.practica.abc.service.EmpleadoService;

@RestController
@RequestMapping("/queryDSL")
public class QueryDSLWebService {
	
	EmpleadoRepository eR;
	EmpleadoService eS;
	
	public QueryDSLWebService(EmpleadoRepository eR, EmpleadoService eS) {
		this.eR = eR;
		this.eS = eS;
	}

	@GetMapping("/buscarPorDepartamento/{id}")
	public List<Empleado> buscarPorDepartamento(@PathVariable("id") Long id) {
		
		return eR.findByDepartamentoId(id);
	}
	
	@GetMapping("/buscarPorSalarioBaseMayorA/{salarioBase}")
	public List<Empleado> buscarPorSalarioBaseMayorA(@PathVariable("salarioBase") BigDecimal salarioBase) {
		
		return eR.findBySalarioBaseGreaterThan(salarioBase);
	}
	
	@GetMapping("/buscarPorDepartamentoYSalarioMin")
	public List<Empleado> buscarPorDepartamentoYSalarioMin(
			@RequestParam("departamentoId") Long departamentoId,
			@RequestParam("salarioBase") BigDecimal salarioBase) {
		return eR.findByDepartamentoIdAndSalarioBaseGreaterThanEqual(departamentoId, salarioBase);
	}
	
	@GetMapping("/buscarPorDepartamentoYBonoMin")
	public List<Empleado> buscarPorDepartamentoYBonoMin(
			@RequestParam("departamentoId") Long departamentoId,
			@RequestParam("bono") BigDecimal bono) {
		return eR.findByDepartamentoIdAndBonoGreaterThanEqual(departamentoId, bono);
	}
	
	@GetMapping("/buscarPorRangoSalarioYDepartamento")
	public List<Empleado> buscarPorRangoSalarioYDepartamento(
			@RequestParam("salarioMin") BigDecimal salarioMin,
			@RequestParam("salarioMax") BigDecimal salarioMax,
			@RequestParam("departamentoId") Long departamentoId) {
		return eR.findBySalarioBaseBetweenAndDepartamentoId(salarioMin, salarioMax, departamentoId);
	}
	
	@GetMapping("/buscarPorRangoBonoYDepartamento")
	public List<Empleado> buscarPorRangoBonoYDepartamento(
			@RequestParam("bonoMin") BigDecimal bonoMin,
			@RequestParam("bonoMax") BigDecimal bonoMax,
			@RequestParam("departamentoId") Long departamentoId) {
		return eR.findByBonoBetweenAndDepartamentoId(bonoMin, bonoMax, departamentoId);
	}
	
	@GetMapping("/buscarPorNombreYDepartamento")
	public List<Empleado> buscarPorNombreYDepartamento(
			@RequestParam("nombre") String nombre,
			@RequestParam("departamentoId") Long departamentoId) {
		return eR.findByNombreContainingIgnoreCaseAndDepartamentoId(nombre, departamentoId);
	}
	
	@GetMapping("/buscarPorNombreYSalarioMin")
	public List<Empleado> buscarPorNombreYSalarioMin(
			@RequestParam("nombre") String nombre,
			@RequestParam("salarioBase") BigDecimal salarioBase) {
		return eR.findByNombreContainingIgnoreCaseAndSalarioBaseGreaterThanEqual(nombre, salarioBase);
	}
	
	@GetMapping("/buscarPorDepartamentoSalarioYBonoMin")
	public List<Empleado> buscarPorDepartamentoSalarioYBonoMin(
			@RequestParam("departamentoId") Long departamentoId,
			@RequestParam("salarioBase") BigDecimal salarioBase,
			@RequestParam("bono") BigDecimal bono) {
		return eR.findByDepartamentoIdAndSalarioBaseGreaterThanEqualAndBonoGreaterThanEqual(departamentoId, salarioBase, bono);
	}
	
	@GetMapping("/buscarPorNombreDepartamentoYSalarioMin")
	public List<Empleado> buscarPorNombreDepartamentoYSalarioMin(
			@RequestParam("nombre") String nombre,
			@RequestParam("departamentoId") Long departamentoId,
			@RequestParam("salarioBase") BigDecimal salarioBase) {
		return eR.findByNombreContainingIgnoreCaseAndDepartamentoIdAndSalarioBaseGreaterThanEqual(nombre, departamentoId, salarioBase);
	}
	

	
	@GetMapping("/page")
	public Page<Empleado> findAllPaged(Pageable pageable) {
		return eS.buscarTodosPaginado(pageable);
	}
	
	@GetMapping("/page/departamento")
	public Page<Empleado> findByDepartamentoPaged(
			@RequestParam("departamentoId") Long departamentoId,
			Pageable pageable) {
		return eS.buscarPorDepartamentoPaginado(departamentoId, pageable);
	}
	
	@GetMapping("/page/salarioMinimo")
	public Page<Empleado> findBySalarioMinimoPaged(
			@RequestParam("salarioMinimo") BigDecimal salarioMinimo,
			Pageable pageable) {
		return eS.buscarPorSalarioMinimoPaginado(salarioMinimo, pageable);
	}
}
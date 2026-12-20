package com.practica.abc.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.practica.abc.entity.Empleado;

@Repository("empleadoRepository")
public interface EmpleadoRepository extends JpaRepository<Empleado, Long>{
	
	List<Empleado> findByDepartamentoId(Long departamentoId);
	
	List<Empleado> findBySalarioBaseGreaterThan(BigDecimal salarioBase);
	
	List<Empleado> findByDepartamentoIdAndSalarioBaseGreaterThanEqual(Long departamentoId, BigDecimal salarioBase);
	
	List<Empleado> findByDepartamentoIdAndBonoGreaterThanEqual(Long departamentoId, BigDecimal bono);
	
	List<Empleado> findBySalarioBaseBetweenAndDepartamentoId(BigDecimal salarioMin, BigDecimal salarioMax, Long departamentoId);
	
	List<Empleado> findByBonoBetweenAndDepartamentoId(BigDecimal bonoMin, BigDecimal bonoMax, Long departamentoId);
	
	List<Empleado> findByNombreContainingIgnoreCaseAndDepartamentoId(String nombre, Long departamentoId);
	
	List<Empleado> findByNombreContainingIgnoreCaseAndSalarioBaseGreaterThanEqual(String nombre, BigDecimal salarioBase);
	
	List<Empleado> findByDepartamentoIdAndSalarioBaseGreaterThanEqualAndBonoGreaterThanEqual(Long departamentoId, BigDecimal salarioBase, BigDecimal bono);
	
	List<Empleado> findByNombreContainingIgnoreCaseAndDepartamentoIdAndSalarioBaseGreaterThanEqual(String nombre, Long departamentoId, BigDecimal salarioBase);
	
	@Query(
	        value = "SELECT * FROM EMPLEADO",
	        nativeQuery = true
	)
	List<Empleado> listarTodos();
	
	@Query(
	        value = "SELECT * FROM EMPLEADO WHERE DEPARTAMENTO_ID = :departamentoId",
	        nativeQuery = true
	)
	List<Empleado> listarPorDepartamento(Long departamentoId);
	
	@Query(
	        value = "SELECT * FROM EMPLEADO WHERE SALARIO_BASE >= :salarioMinimo",
	        nativeQuery = true
	)
	List<Empleado> listarPorSalarioMinimo(BigDecimal salarioMinimo);
}
package com.practica.abc.service;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.List;
import java.util.Map;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import com.practica.abc.dto.AnalizarEmpleadosDTO;
import com.practica.abc.entity.Empleado;
import com.practica.abc.repository.EmpleadoRepository;

@Repository
public class EmpleadoService {

	private final NamedParameterJdbcTemplate npjt;
	EmpleadoRepository eR;

	EmpleadoService(NamedParameterJdbcTemplate npjt, EmpleadoRepository eR) {
		this.npjt = npjt;
		this.eR = eR;
	}
	
	public int guardar(Empleado e) {
		
		String sql = """
				INSERT INTO EMPLEADO
				VALUES(SQ_EMPLEADOS_ID.NEXTVAL,:salario_base,:bono,:departamento_id,:nombre)
				""";
	
		MapSqlParameterSource p = new MapSqlParameterSource()				
				.addValue("salario_base", e.getSalarioBase())
				.addValue("bono", e.getBono())
				.addValue("departamento_id", e.getDepartamentoId())
				.addValue("nombre", e.getNombre());
		
		return npjt.update(sql, p);
	}
	
	public int eliminar(Long id) {
		
		String sql = """
				DELETE FROM EMPLEADO
				WHERE ID = :id
				""";
		
		return npjt.update(sql,	new MapSqlParameterSource("id", id));
	}
	
	public Empleado buscar(Long id) {

		String sql = """
				SELECT id, nombre, salario_base, bono, departamento_id
				FROM EMPLEADO
				WHERE ID = :id
				""";
		
		try {
	        return npjt.queryForObject(
	                sql,
	                new MapSqlParameterSource("id", id),
	                new BeanPropertyRowMapper<>(Empleado.class)
	        );
	    } catch (EmptyResultDataAccessException ex) {
	        return null;
	    }
	}
	
	public int actualizar(Long id, Empleado e) {
		
		String sql = """
				UPDATE EMPLEADO
				SET salario_base=:salario_base,bono=:bono,departamento_id=:departamento_id,nombre=:nombre
				WHERE ID = :id
				""";
		
		MapSqlParameterSource p = new MapSqlParameterSource()
				.addValue("id", id)
				.addValue("salario_base", e.getSalarioBase())
				.addValue("bono", e.getBono())
				.addValue("departamento_id", e.getDepartamentoId())
				.addValue("nombre", e.getNombre());
		
		return npjt.update(sql, p);
	}
	
	public int actSalarioDepto(Long departamentoId, BigDecimal porcentajeIncremento, String aplicarSalarioBono) {
	    SimpleJdbcCall sjc = new SimpleJdbcCall(npjt.getJdbcTemplate())
	            .withSchemaName("PL_USER")
	            .withCatalogName("OPERACIONES_EMPLEADOS")
	            .withFunctionName("ACT_SALARIO_DEPTO")
	            .withoutProcedureColumnMetaDataAccess()
	            .declareParameters(
	                    new SqlOutParameter("RETURN_VALUE", Types.NUMERIC),
	                    new SqlParameter("p_id_departamento", Types.NUMERIC),
	                    new SqlParameter("p_porcentaje_incremento", Types.NUMERIC),
	                    new SqlParameter("p_aplicar_a_salario_bono", Types.VARCHAR)
	            );

	    SqlParameterSource params = new MapSqlParameterSource()
	            .addValue("p_id_departamento", departamentoId)
	            .addValue("p_porcentaje_incremento", porcentajeIncremento)
	            .addValue("p_aplicar_a_salario_bono", aplicarSalarioBono);

	    Number totalActualizados = sjc.executeFunction(Number.class, params);
	    return totalActualizados != null ? totalActualizados.intValue() : 0;
	}	
	
	public AnalizarEmpleadosDTO analizarEmpleados(Long departamentoId) {
	    SimpleJdbcCall sjc = new SimpleJdbcCall(npjt.getJdbcTemplate())
	            .withSchemaName("PL_USER")
	            .withCatalogName("OPERACIONES_EMPLEADOS")
	            .withProcedureName("ANALIZAR_EMPLEADOS")
	            .withoutProcedureColumnMetaDataAccess()
	            .declareParameters(
	                    new SqlParameter("p_departamento_id", Types.NUMERIC),
	                    new SqlOutParameter("p_total_empleados", Types.NUMERIC),
	                    new SqlOutParameter("p_salario_promedio", Types.NUMERIC),
	                    new SqlOutParameter("p_empleados_altos", Types.NUMERIC)
	            );

	    SqlParameterSource params = new MapSqlParameterSource()
	            .addValue("p_departamento_id", departamentoId);

	    Map<String, Object> out = sjc.execute(params);

	    Number total = (Number) out.get("p_total_empleados");
	    Number promedio = (Number) out.get("p_salario_promedio");
	    Number altos = (Number) out.get("p_empleados_altos");

	    return new AnalizarEmpleadosDTO(
	            total != null ? total.intValue() : 0,
	            promedio != null ? new BigDecimal(promedio.toString()) : BigDecimal.ZERO,
	            altos != null ? altos.intValue() : 0
	    );
	}
	
	public Page<Empleado> buscarTodosPaginado(Pageable pageable) {
	    List<Empleado> todos = eR.listarTodos();

	    int start = (int) pageable.getOffset();
	    int end = Math.min(start + pageable.getPageSize(), todos.size());

	    List<Empleado> contenido = start >= todos.size()
	            ? List.of()
	            : todos.subList(start, end);

	    return new PageImpl<>(contenido, pageable, todos.size());
	}
	
	public Page<Empleado> buscarPorDepartamentoPaginado(Long departamentoId, Pageable pageable) {
	    List<Empleado> lista = eR.listarPorDepartamento(departamentoId);

	    int start = (int) pageable.getOffset();
	    int end = Math.min(start + pageable.getPageSize(), lista.size());

	    List<Empleado> contenido = start >= lista.size()
	            ? List.of()
	            : lista.subList(start, end);

	    return new PageImpl<>(contenido, pageable, lista.size());
	}
	
	public Page<Empleado> buscarPorSalarioMinimoPaginado(BigDecimal salarioMinimo, Pageable pageable) {
	    List<Empleado> lista = eR.listarPorSalarioMinimo(salarioMinimo);

	    int start = (int) pageable.getOffset();
	    int end = Math.min(start + pageable.getPageSize(), lista.size());

	    List<Empleado> contenido = start >= lista.size()
	            ? List.of()
	            : lista.subList(start, end);

	    return new PageImpl<>(contenido, pageable, lista.size());
	}
}
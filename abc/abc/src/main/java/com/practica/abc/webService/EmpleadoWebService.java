package com.practica.abc.webService;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practica.abc.dto.AnalizarEmpleadosDTO;
import com.practica.abc.dto.EmpleadoDTO;
import com.practica.abc.entity.Empleado;
import com.practica.abc.respuestaapi.ApiResponse;
import com.practica.abc.service.EmpleadoService;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/empleado")
public class EmpleadoWebService {
	
	private final EmpleadoService eS;
	private final ObjectMapper objectMapper;
	
	public static final String EMPLEADO_NOTFOUND = "Empleado no encontrado.";
	EmpleadoWebService(EmpleadoService cS, ObjectMapper objectMapper) {
		this.eS = cS;
		this.objectMapper = objectMapper;
	}
	
	@PostMapping("/guardar")
	public void guardar(@RequestBody EmpleadoDTO empleadoDto) {
		Empleado e = objectMapper.convertValue(empleadoDto, Empleado.class);
		
		eS.guardar(e);
	}
	
	@PostMapping("/eliminar/{id}")
	public ResponseEntity<String> eliminar(@PathVariable("id") Long id) {
		if(eS.eliminar(id) != 0) {
			return ResponseEntity.ok("Empleado eliminado correctamente.");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(EMPLEADO_NOTFOUND);
	}
	
	@GetMapping("/buscar/{id}")
	public ResponseEntity<ApiResponse<EmpleadoDTO>> buscar(@PathVariable("id") Long id) {
		ApiResponse<EmpleadoDTO> aR = new ApiResponse<>();
		Empleado e = eS.buscar(id);
		
		if (e != null) {
			EmpleadoDTO dto = objectMapper.convertValue(e, EmpleadoDTO.class);
			
			aR.setInfo("Empleado encontrado.");
			aR.setData(dto);
			
			return ResponseEntity.ok(aR);
		}
		
		
		aR.setInfo(EMPLEADO_NOTFOUND);
		aR.setData(null);
		
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.body(aR);
	}
	
	@PostMapping("/actualizar/{id}")
	public ResponseEntity<String> actualizar(@PathVariable("id") Long id, @RequestBody EmpleadoDTO empleadoDto) {
		Empleado e = objectMapper.convertValue(empleadoDto, Empleado.class);
		
		if(eS.actualizar(id, e) != 0) {
			return ResponseEntity.ok("Empleado actualizado correctamente.");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(EMPLEADO_NOTFOUND);
	}
	
	@PostMapping("/funcion")
	public ResponseEntity<String> funcion(@RequestParam("id") Long departamentoId, @RequestParam("porcentaje") BigDecimal porcentajeIncremento, @RequestParam("salarioBono") String aplicarSalarioBono) {
		int totalActualizado = eS.actSalarioDepto(departamentoId, porcentajeIncremento, aplicarSalarioBono);
		
		if(totalActualizado != 0) {
			return ResponseEntity.ok("Se actualizaron " + totalActualizado + " empleados.");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se actualizó algún empleado, puede que no hayas enviado los parametros correctos.");
	}
	
	@PostMapping("/procedimiento/{id}")
	public ResponseEntity<AnalizarEmpleadosDTO> procedimiento(@PathVariable("id") Long id) {
		
		AnalizarEmpleadosDTO a = eS.analizarEmpleados(id);
		
		if(a != null) {
			return ResponseEntity.ok(a);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(a);
	}
}
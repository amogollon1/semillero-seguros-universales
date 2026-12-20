package seguni.practica4.lecturaexcel.dto;

import java.util.List;

import lombok.Data;

@Data
public class ResponseDTO{

	String mensaje;
	Integer totalRegistros;
	Integer registrosGuardados;
	Integer registrosRechazados;
	List<ErrorDTO> errores;
}
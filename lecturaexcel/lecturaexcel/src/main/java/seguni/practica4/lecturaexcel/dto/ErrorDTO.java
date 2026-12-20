package seguni.practica4.lecturaexcel.dto;

import java.util.List;

import lombok.Data;

@Data
public class ErrorDTO {

	Integer fila;
	List<String> mensajes;
}
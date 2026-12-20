package seguni.practica4.lecturaexcel.service;

import java.io.InputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class ValidarArchivos {

	public boolean validarTipoArchivo(MultipartFile archivo) {
		if (archivo == null || archivo.isEmpty()) {
	        return false;
	    }

	    String nombre = archivo.getOriginalFilename();
	    if (nombre == null || !nombre.toLowerCase().endsWith(".xlsx")) {
	        return false;
	    }

	    try (InputStream input = archivo.getInputStream();
	         XSSFWorkbook libro = new XSSFWorkbook(input)) {
	        return libro.getNumberOfSheets() > 0;
	    } catch (Exception e) {
	        return false;
	    }
	}
}

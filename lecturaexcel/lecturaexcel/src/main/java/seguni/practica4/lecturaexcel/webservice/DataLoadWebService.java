package seguni.practica4.lecturaexcel.webservice;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import seguni.practica4.lecturaexcel.dto.ResponseDTO;
import seguni.practica4.lecturaexcel.dto.ResultadoDeCargaDTO;
import seguni.practica4.lecturaexcel.service.ClienteService;

@RestController
@RequestMapping("/cargar")
public class DataLoadWebService {

	private static final Log LOG = LogFactory.getLog(DataLoadWebService.class);
	ClienteService cs;
	
	public DataLoadWebService(ClienteService cs) {
		this.cs = cs;
	}
	
	@PostMapping(path="/excel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ResponseDTO> cargarDataExcel (@RequestParam("file") MultipartFile archivo) {
		ResultadoDeCargaDTO resultado = cs.cargarExcel(archivo);
		
		try {	
			
			switch(resultado.getEstadoHttp()) {
				case 400:
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resultado.getRespuesta());

				case 415:
					return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body(resultado.getRespuesta());
					
				case 200:
					return ResponseEntity.ok(resultado.getRespuesta());
					
				default:
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resultado.getRespuesta());
					
			}

		} catch (Exception e) {
			LOG.warn(e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resultado.getRespuesta());
		}
	}
}
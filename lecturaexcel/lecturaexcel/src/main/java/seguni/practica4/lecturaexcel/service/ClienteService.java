package seguni.practica4.lecturaexcel.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import seguni.practica4.lecturaexcel.dto.ErrorDTO;
import seguni.practica4.lecturaexcel.dto.ResponseDTO;
import seguni.practica4.lecturaexcel.dto.ResultadoDeCargaDTO;
import seguni.practica4.lecturaexcel.entity.Cliente;
import seguni.practica4.lecturaexcel.entity.Telefono;
import seguni.practica4.lecturaexcel.repository.ClienteRepository;
import seguni.practica4.lecturaexcel.repository.TelefonoRepository;

@Service
public class ClienteService {

	private static final Log LOG = LogFactory.getLog(ClienteService.class);
	private static final List<String> ENCABEZADOS = List.of(
			"NIT", "DPI", "Primer nombre", "Segundo nombre",
		    "Primer apellido", "Segundo apellido", "Fecha de nacimiento", "Teléfonos"
			);
	
	private final ClienteRepository cr;
	private final TelefonoRepository tr;
	int estadoHttp;
	List<ErrorDTO> errores = new ArrayList<>();

	public ClienteService(ClienteRepository cr, TelefonoRepository tr) {
		this.cr = cr;
		this.tr = tr;
	}

	public ResultadoDeCargaDTO cargarExcel(MultipartFile archivo) {

		ResultadoDeCargaDTO resultado = new ResultadoDeCargaDTO();
		ResponseDTO respuesta = new ResponseDTO();
		
		try {
			
			if(!validarTipoArchivo(archivo)) {
				LOG.warn("El tipo de archivo no es un .xlsx");
				
				return guardarResultadoConError(resultado, respuesta, 417, "El archivo enviado no es un Excel.");
			}
			
			InputStream input = archivo.getInputStream();
			XSSFWorkbook libro = new XSSFWorkbook(input);
			
			XSSFSheet hoja = libro.getSheetAt(0);
			Iterator<Row> filas = hoja.rowIterator();

			Row primeraFila = hoja.getRow(0);
			
			if(!validarEncabezado(primeraFila)) {
				libro.close();
				input.close();
				
				return guardarResultadoConError(resultado, respuesta, 400, "El archivo no cumple con el formato esperado.");
			}

			if(filas.hasNext()) {
				filas.next();
			}
			
			while (filas.hasNext()) {
				Row fila = filas.next();
				guardarCliente(fila);
			}
			
			libro.close();
			input.close();
			
			resultado.setEstadoHttp(200);
			
			int totalFilasSinEncabezado = hoja.getLastRowNum();
			int totalErrores = errores.size();
			
			respuesta.setMensaje("Carga masiva finalizada.");
			respuesta.setTotalRegistros(totalFilasSinEncabezado);
			respuesta.setRegistrosGuardados(totalFilasSinEncabezado - totalErrores);
			respuesta.setRegistrosRechazados(totalErrores);
			respuesta.setErrores(errores);
			
			resultado.setRespuesta(respuesta);
			return resultado;
			
		} catch (Exception e) {
			LOG.warn(e);
			return guardarResultadoConError(resultado, respuesta, 500, "Se ha detectado un error en el servidor.");
		}
	}

	private String contenido(Cell celda) {
		if (celda == null) {
			return null;
		}
		if (celda.getCellType() == CellType.NUMERIC) {
			return String.valueOf((long) celda.getNumericCellValue());
		}
		return celda.getStringCellValue();
	}
	
	private Long calcularEdad(Date fechaNacimiento) {
		Date ahora = new Date();
		Long edadMilis = ahora.getTime() - fechaNacimiento.getTime();

		return TimeUnit.MILLISECONDS.toDays(edadMilis) / 365;
	}
	
	private void guardarCliente(Row fila) {
		try {
			boolean clienteValido = true;
			List<String> mensajesError = new ArrayList<>();
			Cliente cliente = new Cliente();
			
			String nit = contenido(fila.getCell(0));
			if(validarNit(nit)) {
				cliente.setNit(nit);
			}
			else {
				clienteValido = false;
				mensajesError.add("El NIT no es válido.");
			}
			
			String dpi = contenido(fila.getCell(1));
			if(validarDpi(dpi)) {
				cliente.setDpi(dpi);
			}
			else {
				clienteValido = false;
				mensajesError.add("El DPI no es válido.");
			}
			
			String primerNombre = contenido(fila.getCell(2));
			if(primerNombre != null) {
				cliente.setPrimerNombre(primerNombre);
			}
			else {
				clienteValido = false;
				mensajesError.add("El primer nombre es obligatorio.");
			}
			
			cliente.setSegundoNombre(contenido(fila.getCell(3)));
			
			String primerApellido = contenido(fila.getCell(4));
			if(primerApellido != null) {
				cliente.setPrimerApellido(primerApellido);
			}
			else {
				clienteValido = false;
				mensajesError.add("El primer apellido es obligatorio.");
			}
			
			cliente.setSegundoApellido(contenido(fila.getCell(5)));

			Cell celdaFecha = fila.getCell(6);
			if (celdaFecha != null && celdaFecha.getCellType() == CellType.NUMERIC) {
				
				Date fechaNacimiento = celdaFecha.getDateCellValue();
				cliente.setFechaNacimiento(fechaNacimiento);
				
				Long edad = calcularEdad(fechaNacimiento);
				cliente.setEdad(edad);
			}
			else {
				clienteValido = false;
				mensajesError.add("La fecha de nacimiento es obligatoria.");
			}
			
			if(clienteValido) {
				cr.save(cliente);
				
				String telefonos = contenido(fila.getCell(7));
				guardarTelefonos(cliente, telefonos);
			}
			
			guardarError(fila.getRowNum() + 1, mensajesError);
			
		} catch (Exception e) {
			LOG.warn(e);
		}
	}
	
	private boolean validarEncabezado(Row primeraFila) {
		for(int i = 0; i < ENCABEZADOS.size(); i++) {
			
			if(!ENCABEZADOS.get(i).equals(primeraFila.getCell(i).getStringCellValue())) {	
				LOG.warn("El archivo no cuenta con un encabezado valido");
				return false;
			}
		}
		return true;
	}
	
	private boolean validarTipoArchivo(MultipartFile archivo) {
		String nombreArchivo = archivo.getOriginalFilename();
		String finalNombreArchivo = nombreArchivo.substring(nombreArchivo.length() - 5);
		
		LOG.info(finalNombreArchivo);
		return ".xlsx".equals(finalNombreArchivo);
	}
	
	private void guardarTelefonos(Cliente c, String telefonos) {
		
		if (telefonos == null || telefonos.isBlank()) {
	        return;
	    }

	    Arrays.stream(telefonos.split("\\|"))
	            .map(String::trim)
	            .filter(num -> num.matches("\\d{8}"))
	            .forEach(num -> guardarTelefonoValido(c, num));
	}
	
	private void guardarTelefonoValido(Cliente c, String numero) {
		Telefono t = new Telefono();
		t.setNumTelefono(numero);
		t.setCliente(c);
		
		LOG.info(numero);
		tr.save(t);
	}
	
	public boolean validarNit(String nit) {
	    if (nit == null) {
	        return false;
	    }

	    String limpio = nit.replaceAll("[\\s-]", "").toUpperCase();
	    if ("CF".equals(limpio)) {
	        return true;
	    }

	    if (!limpio.matches("\\d+[0-9K]")) {
	        return false;
	    }

	    String cuerpo = limpio.substring(0, limpio.length() - 1);
	    char verificador = limpio.charAt(limpio.length() - 1);

	    int suma = 0;
	    int factor = cuerpo.length() + 1;
	    for (int i = 0; i < cuerpo.length(); i++) {
	        suma += Character.getNumericValue(cuerpo.charAt(i)) * factor;
	        factor--;
	    }

	    int mod = suma % 11;
	    int calculado = (11 - mod) % 11;
	    char esperado = (calculado == 10) ? 'K' : Character.forDigit(calculado, 10);

	    return verificador == esperado;
	}

	public boolean validarDpi(String dpi) {
	    if (dpi == null) {
	        return false;
	    }

	    String limpio = dpi.replaceAll("[\\s-]", "");
	    if (!limpio.matches("\\d{13}")) {
	        return false;
	    }

	    int verificador = Character.getNumericValue(limpio.charAt(8));
	    int depto = Integer.parseInt(limpio.substring(9, 11));
	    int muni = Integer.parseInt(limpio.substring(11, 13));

	    if (depto < 1 || depto > 22 || muni < 1) {
	        return false;
	    }

	    int[] municipiosPorDepto = {
	        17, 8, 16, 16, 13, 14, 19, 8, 24, 21,
	        9, 30, 32, 21, 8, 17, 14, 5, 11, 11,
	        7, 17
	    };

	    if (muni > municipiosPorDepto[depto - 1]) {
	        return false;
	    }

	    int total = 0;
	    for (int i = 0; i < 8; i++) {
	        int digito = Character.getNumericValue(limpio.charAt(i));
	        total += digito * (i + 2);
	    }

	    int esperado = total % 11;
	    if (esperado == 10) {
	        return false;
	    }

	    return esperado == verificador;
	}
	
	private void guardarError(int numFila, List<String> mensajes) {
		ErrorDTO error = new ErrorDTO();
		error.setFila(numFila);
		error.setMensajes(mensajes);
		
		errores.add(error);
	}
	
	private ResultadoDeCargaDTO guardarResultadoConError(ResultadoDeCargaDTO resultado, ResponseDTO respuesta, int estadoHttp, String mensaje) {
		resultado.setEstadoHttp(estadoHttp);
		respuesta.setMensaje(mensaje);
		resultado.setRespuesta(respuesta);
		
		return resultado;
	}
}
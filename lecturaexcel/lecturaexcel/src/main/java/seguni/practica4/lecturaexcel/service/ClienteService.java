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
import org.apache.poi.ss.usermodel.DateUtil;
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
	private final ValidarArchivos va;
	int estadoHttp;

	public ClienteService(ClienteRepository cr, TelefonoRepository tr, ValidarArchivos va) {
		this.cr = cr;
		this.tr = tr;
		this.va = va;
	}

	public ResultadoDeCargaDTO cargarExcel(MultipartFile archivo) {

		ResultadoDeCargaDTO resultado = new ResultadoDeCargaDTO();
		ResponseDTO respuesta = new ResponseDTO();
		List<ErrorDTO> errores = new ArrayList<>();
		List<String> nits = new ArrayList<>();
		List<String> dpis = new ArrayList<>();
		int totalRegistros = 0;
		int registrosRechazados = 0;
		
		try {
			
			if(!va.validarTipoArchivo(archivo)) {
				return guardarResultadoConError(resultado, respuesta, 415, "El archivo enviado no es un Excel.");
			}
			
			InputStream input = archivo.getInputStream();
			XSSFWorkbook libro = new XSSFWorkbook(input);
			
			XSSFSheet hoja = libro.getSheetAt(0);
			Iterator<Row> filas = hoja.rowIterator();

			Row primeraFila = hoja.getRow(0);
			
			if(primeraFila == null || !validarEncabezado(primeraFila)) {
				libro.close();
				input.close();
				
				return guardarResultadoConError(resultado, respuesta, 400, "El archivo no cumple con el formato esperado.");
			}

			if(filas.hasNext()) {
				filas.next();
			}
			
			while (filas.hasNext()) {
				Row fila = filas.next();
				totalRegistros++;
				
				if(!guardarCliente(fila, errores, nits, dpis)) {
					registrosRechazados++;
				}
			}
			
			libro.close();
			input.close();
			
			resultado.setEstadoHttp(200);
			respuesta.setMensaje("Carga masiva finalizada.");
			respuesta.setTotalRegistros(totalRegistros);
			respuesta.setRegistrosGuardados(totalRegistros - registrosRechazados);
			respuesta.setRegistrosRechazados(registrosRechazados);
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
	
	private boolean guardarCliente(Row fila, List<ErrorDTO> errores, List<String> nits, List<String> dpis) {
		List<String> mensajesError = new ArrayList<>();
		boolean clienteOk = false;
		try {

			Cliente cliente = new Cliente();
			
			String nit = contenido(fila.getCell(0));
			if(validarNit(nit, nits)) {
				cliente.setNit(nit);
			}
			else {
				mensajesError.add("El NIT es inválido o ya se guardó anteriormente.");
			}
			
			String dpi = contenido(fila.getCell(1));
			if(validarDpi(dpi, dpis)) {
				cliente.setDpi(dpi);
			}
			else {
				mensajesError.add("El DPI es inválido o ya se guardó anteriormente.");
			}
			
			String primerNombre = contenido(fila.getCell(2));
			if(validarObligatorio(primerNombre)) {
				cliente.setPrimerNombre(primerNombre);
			}
			else {
				mensajesError.add("El primer nombre es obligatorio.");
			}
			
			String segundoNombre = contenido(fila.getCell(3));
			cliente.setSegundoNombre(validarNoObligatorio(segundoNombre));
			
			String primerApellido = contenido(fila.getCell(4));
			if(validarObligatorio(primerApellido)) {
				cliente.setPrimerApellido(primerApellido);
			}
			else {
				mensajesError.add("El primer apellido es obligatorio.");
			}
			
			String segundoApellido = contenido(fila.getCell(5));
			cliente.setSegundoApellido(validarNoObligatorio(segundoApellido));
			
			Cell celdaFecha = fila.getCell(6);
			if (!validarFecha(celdaFecha, cliente)) {
				mensajesError.add("La fecha de nacimiento no fue enviada o no cumple el formato.");
			}
			
			clienteOk = mensajesError.isEmpty();
			String telefonos = contenido(fila.getCell(7));
			telefonosMalos(telefonos, mensajesError);
			
			if(clienteOk) {
				cr.save(cliente);
				guardarTelefonos(cliente, telefonos);
			}
			
			
			
		} catch (Exception e) {
			LOG.warn(e);
			mensajesError.add("Se detectó un error inesperado.");
		}
		if(!mensajesError.isEmpty()) {
			guardarError(fila.getRowNum() + 1, mensajesError, errores);
		}
		
		return clienteOk;
	}
	
	private boolean validarEncabezado(Row primeraFila) {
		for(int i = 0; i < ENCABEZADOS.size(); i++) {
			
			if(!ENCABEZADOS.get(i).equals(primeraFila.getCell(i).getStringCellValue())) {	
				LOG.warn("El archivo no cuenta con un encabezado válido");
				return false;
			}
		}
		return true;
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
	
	private void guardarError(int numFila, List<String> mensajes, List<ErrorDTO> errores) {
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
	
	private boolean validarObligatorio(String contenido) {
		return contenido != null && !contenido.isBlank();
	}
	
	private String validarNoObligatorio(String contenido) {
		if(contenido != null && contenido.isBlank()) {
			return null;
		}
		return contenido;
	}
	
	private boolean validarFecha(Cell celdaFecha, Cliente cliente) {
		if (celdaFecha != null && celdaFecha.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(celdaFecha)) {
			
			try {
				Date fechaNacimiento = celdaFecha.getDateCellValue();
				Date ahora = new Date();
				
				if(!fechaNacimiento.after(ahora)) {
					cliente.setFechaNacimiento(fechaNacimiento);
					
					Long edad = calcularEdad(fechaNacimiento);
					cliente.setEdad(edad);
					
					return true;
				}
			}
			catch (Exception e) {
				LOG.warn(e);
			}
		}
		return false;
	}
	
	private void telefonosMalos(String telefonos, List<String> mensajesError) {
		if(telefonos == null || telefonos.isBlank()) {
			mensajesError.add("No se encontró algún número de teléfono.");
		}
		else {
			Arrays.stream(telefonos.split("\\|"))
            .map(String::trim)
            .filter(num -> !num.matches("\\d{8}"))
            .forEach(num -> mensajesError.add("No se guardó el número '" + num + "' porque no cumple el formato."));
		}
	}
	
	private boolean validarNit(String nit, List<String> nits) {
	    if (nit == null) {
	        return false;
	    }

	    if(nits.contains(nit)) {
	    	return false;
	    }
	    nits.add(nit);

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

	    return verificador == esperado && cr.findByNit(nit).isEmpty();
	}

	private boolean validarDpi(String dpi, List<String> dpis) {
	    if (dpi == null) {
	        return false;
	    }

	    if(dpis.contains(dpi)) {
	    	return false;
	    }
	    dpis.add(dpi);
	    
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

	    return esperado == verificador && cr.findByDpi(dpi).isEmpty();
	}
}
package seguni.practica4.lecturaexcel.prueba;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

@Component
public class PruebaLectura {
	
	private static final Log LOG = LogFactory.getLog(PruebaLectura.class);
	
	public void prueba() {

		File archivo = new File("Data.xlsx");
		
		try {
			InputStream input = new FileInputStream(archivo);
			
			XSSFWorkbook libro = new XSSFWorkbook(input);

			XSSFSheet hoja = libro.getSheetAt(0);
			
			Iterator<Row> filas = hoja.rowIterator();
			Iterator<Cell> columnas = null;
			
			Row filaActual = null;
			Cell columnaActual = null;
			
			while (filas.hasNext()) {
				
				filaActual = filas.next();
				columnas = filaActual.cellIterator();
				
				while (columnas.hasNext()) {
					
					columnaActual = columnas.next();
					
					if(columnaActual.getCellType() == CellType.STRING) {
						String valor = columnaActual.getStringCellValue();
						
						LOG.info(valor);
					}
					
					if(columnaActual.getCellType() == CellType.NUMERIC) {
						double valor = columnaActual.getNumericCellValue();
						
						LOG.info(valor);
					}
					
					if(columnaActual.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(columnaActual)) {
						
						SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
						Date fecha = columnaActual.getDateCellValue();
						
						LOG.info(formato.format(fecha));
					}
					
				}
			}
			
			input.close();
			libro.close();
		}
		catch (Exception e) {
			LOG.warn(e);
		}	
	}
}
package strategy;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private static final Log log = LogFactory.getLog(PagoService.class);
    private final Map<String, MetodoPago> estrategiasPorMetodo;

    public PagoService(List<MetodoPago> estrategias) {
        this.estrategiasPorMetodo = estrategias.stream()
                .collect(Collectors.toMap(
                        MetodoPago::metodo,
                        Function.identity()
                ));
    }

    public void pagar(String metodo, double monto) {
        if (metodo == null) {
            log.warn("El metodo de pago no puede ser nulo.");
            throw new IllegalArgumentException("El metodo de pago es obligatorio.");
        }

        MetodoPago estrategia = estrategiasPorMetodo.get(metodo.toUpperCase());
        if (estrategia == null) {
            log.warn("Metodo de pago no soportado: " + metodo);
            throw new IllegalArgumentException("Metodo de pago no soportado: " + metodo);
        }

        estrategia.procesarPago(monto);
    }
}
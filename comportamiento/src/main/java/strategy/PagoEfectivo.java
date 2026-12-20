package strategy;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component
public class PagoEfectivo implements MetodoPago {

    private static final Log log = LogFactory.getLog(PagoEfectivo.class);

    @Override
    public String metodo() {
        return "EFECTIVO";
    }

    @Override
    public void procesarPago(double monto) {
        log.info("Registrando pago en efectivo por Q." + monto + ".");
    }
}
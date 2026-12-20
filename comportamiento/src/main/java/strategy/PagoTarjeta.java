package strategy;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component
public class PagoTarjeta implements  MetodoPago {

    private static final Log log = LogFactory.getLog(PagoTarjeta.class);

    @Override
    public String metodo() {
        return "TARJETA";
    }

    @Override
    public void procesarPago(double monto) {
        double comision = monto * 0.03;
        double total = monto + comision;
        log.info("Procesando pago con tarjeta por Q." + total + " (base: Q." + monto + ", comision 3%: Q." + comision + ").");
    }
}
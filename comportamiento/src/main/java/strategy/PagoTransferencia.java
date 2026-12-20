package strategy;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component
public class PagoTransferencia implements MetodoPago {

    private static final Log log = LogFactory.getLog(PagoTransferencia.class);

    @Override
    public String metodo() {
        return "TRANSFERENCIA";
    }

    @Override
    public void procesarPago(double monto) {
        log.info("Generando orden de transferencia bancaria por Q." + monto + ".");
    }
}
package state;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component("estadoEnTierra")
public class EstadoEnTierra implements EstadoDron {

    private static final Log log = LogFactory.getLog(EstadoEnTierra.class);

    @Override
    public void volar(DronContexto dron) {
        log.info("Despegando. El dron esta volando.");
        dron.setEstadoActual(dron.getEstadoVolando());
    }

    @Override
    public void grabar(DronContexto dron) {
        log.warn("No se puede grabar, el dron esta en tierra.");
    }

    @Override
    public void aterrizar(DronContexto dron) {
        log.info("El dron ya esta en tierra.");
    }
}
package state;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component("estadoVolando")
public class EstadoVolando implements EstadoDron {

    private static final Log log = LogFactory.getLog(EstadoVolando.class);

    @Override
    public void volar(DronContexto dron) {
        log.info("El dron ya esta volando.");
    }

    @Override
    public void grabar(DronContexto dron) {
        log.info("Grabacion iniciada.");
    }

    @Override
    public void aterrizar(DronContexto dron) {
        log.info("Iniciando aterrizaje.");
        dron.setEstadoActual(dron.getEstadoEnTierra());
    }
}
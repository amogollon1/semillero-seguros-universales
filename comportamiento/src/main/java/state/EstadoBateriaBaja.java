package state;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component("estadoBateriaBaja")
public class EstadoBateriaBaja implements EstadoDron {

    private static final Log log = LogFactory.getLog(EstadoBateriaBaja.class);

    public void activarAterrizajeAutomatico(DronContexto dron) {
        log.warn("ALERTA: Bateria baja! Iniciando aterrizaje automatico.");
        aterrizar(dron);
    }

    @Override
    public void volar(DronContexto dron) {
        log.warn("Vuelo bloqueado, bateria baja.");
    }

    @Override
    public void grabar(DronContexto dron) {
        log.warn("Grabacion bloqueada, bateria baja.");
    }

    @Override
    public void aterrizar(DronContexto dron) {
        log.info("Aterrizaje automatico completado en tierra, la bateria sigue baja.");
        dron.setEstadoActual(dron.getEstadoBateriaBaja());
    }
}
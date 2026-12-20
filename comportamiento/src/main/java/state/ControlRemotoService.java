package state;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ControlRemotoService {

    private final EstadoDron estadoEnTierra;
    private final EstadoDron estadoVolando;
    private final EstadoBateriaBaja estadoBateriaBaja;

    public ControlRemotoService(
            @Qualifier("estadoEnTierra") EstadoDron estadoEnTierra,
            @Qualifier("estadoVolando") EstadoDron estadoVolando,
            @Qualifier("estadoBateriaBaja") EstadoBateriaBaja estadoBateriaBaja) {
        this.estadoEnTierra = estadoEnTierra;
        this.estadoVolando = estadoVolando;
        this.estadoBateriaBaja = estadoBateriaBaja;
    }

    public void probarDron() {
        DronContexto dron = new DronContexto(estadoEnTierra, estadoVolando, estadoBateriaBaja);
        
        //En tierra
        dron.aterrizar();
        dron.grabar();
        dron.volar();
        
        //En aire
        dron.grabar();
        dron.volar();
   
        dron.notificarBateriaBaja();

        // Intenta volar de nuevo tras la alerta
        dron.volar();
        dron.grabar();
    }
}
package templatemethod;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CafeteriaService {

    private final PrepararBebida preparadorCafe;
    private final PrepararBebida preparadorTe;

    public CafeteriaService(
            @Qualifier("prepararCafe") PrepararBebida preparadorCafe,
            @Qualifier("prepararTe") PrepararBebida preparadorTe) {
        this.preparadorCafe = preparadorCafe;
        this.preparadorTe = preparadorTe;
    }

    public void probarBebidas() {
        preparadorCafe.preparacionBebida();
        preparadorTe.preparacionBebida();
    }
}
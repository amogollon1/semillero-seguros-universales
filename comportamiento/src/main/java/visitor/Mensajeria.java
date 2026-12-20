package visitor;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component
public class Mensajeria implements Visitante {

    private static final Log log = LogFactory.getLog(Mensajeria.class);

    @Override
    public void visitar(ClienteResidente residente) {
        log.info("Enviando correo a " + residente.getCorreo()
                + " (" + residente.getNombre() + "): Oferta de seguro medico y de hogar.");
    }

    @Override
    public void visitar(ClienteBanco banco) {
        log.info("Enviando correo a " + banco.getCorreo()
                + " (" + banco.getNombre() + "): Oferta de seguro contra robo e incendio.");
    }
}
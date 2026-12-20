package visitor;

import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

@Service
public class MensajeriaService {

    private static final Log log = LogFactory.getLog(MensajeriaService.class);
    private final Mensajeria mensajeriaVisitor;

    public MensajeriaService(Mensajeria mensajeriaVisitor) {
        this.mensajeriaVisitor = mensajeriaVisitor;
    }

    public void enviarPromociones() {
        List<Cliente> clientes = List.of(
                new ClienteResidente("Juan Lopez", "juan.lopez@correo.com"),
                new ClienteBanco("Banco Central", "seguros@bancocentral.com")
        );

        log.info("Iniciando envio de mensajes promocionales de seguros.");
        clientes.forEach(c -> {
        	c.aceptar(mensajeriaVisitor);
        	});
    }
}
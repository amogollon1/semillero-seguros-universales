package templatemethod;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component("prepararCafe")
public class PrepararCafe extends PrepararBebida {

    private static final Log log = LogFactory.getLog(PrepararCafe.class);

    @Override
    protected void prepararIngredientePrincipal() {
        log.info("2. Moliendo cafe.");
    }

    @Override
    protected void agregarExtra() {
        log.info("4. Agregando de canela y leche.");
    }
}
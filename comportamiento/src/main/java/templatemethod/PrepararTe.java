package templatemethod;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;

@Component("prepararTe")
public class PrepararTe extends PrepararBebida {

    private static final Log log = LogFactory.getLog(PrepararTe.class);

    @Override
    protected void prepararIngredientePrincipal() {
        log.info("2. Infusionando hojas de te.");
    }

    @Override
    protected void agregarExtra() {
        log.info("4. Agregando limón y miel.");
    }
}
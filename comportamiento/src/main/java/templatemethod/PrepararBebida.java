package templatemethod;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public abstract class PrepararBebida {

    private static final Log log = LogFactory.getLog(PrepararBebida.class);

    public final void preparacionBebida() {
        hervirAgua();
        prepararIngredientePrincipal();
        servirEnTaza();
        agregarExtra();
        log.info("Bebida lista para entregar.");
    }

    protected void hervirAgua() {
        log.info("1. Hirviendo agua.");
    }

    protected abstract void prepararIngredientePrincipal();

    protected void servirEnTaza() {
        log.info("3. Sirviendo en la taza.");
    }

    protected abstract void agregarExtra();
}
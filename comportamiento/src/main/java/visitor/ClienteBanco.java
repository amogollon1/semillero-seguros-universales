package visitor;

public class ClienteBanco extends Cliente {

    public ClienteBanco(String nombre, String correo) {
        super(nombre, correo);
    }

    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitar(this);
    }
}
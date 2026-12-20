package visitor;

public class ClienteResidente extends Cliente {

    public ClienteResidente(String nombre, String correo) {
        super(nombre, correo);
    }

    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitar(this);
    }
}
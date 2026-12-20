package visitor;

public abstract class Cliente {
    private final String nombre;
    private final String correo;

    protected Cliente(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public abstract void aceptar(Visitante visitante);
}
package state;

public interface EstadoDron {
    void volar(DronContexto dron);
    void grabar(DronContexto dron);
    void aterrizar(DronContexto dron);
}
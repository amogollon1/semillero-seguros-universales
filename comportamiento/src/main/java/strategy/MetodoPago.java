package strategy;

public interface MetodoPago {
    String metodo();
    void procesarPago(double monto);
}
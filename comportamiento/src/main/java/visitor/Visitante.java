package visitor;

public interface Visitante {
    void visitar(ClienteResidente residente);
    void visitar(ClienteBanco banco);
}
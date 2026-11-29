package cl.duoc.SedeR.modelo;

public interface IGestionStock {
    void agregarStock(int cantidad);

    void descontarStock(int cantidad);
}

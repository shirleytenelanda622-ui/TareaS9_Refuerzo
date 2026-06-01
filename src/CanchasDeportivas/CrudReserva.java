package CanchasDeportivas;

public interface CrudReserva {
    void registrar();
    void mostrar();
    void actualizar();
    void eliminarReserva();
    double calcularTotalHoras();
    void clienteMayorReserva();
}

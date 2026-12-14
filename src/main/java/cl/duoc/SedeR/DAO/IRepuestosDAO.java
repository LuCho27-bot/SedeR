package cl.duoc.SedeR.DAO;
import cl.duoc.SedeR.modelo.Repuestos;
import java.util.List;

public interface IRepuestosDAO {
    boolean insertarRepuestos(Repuestos repuestos);
    boolean actualizarRepuestos(Repuestos repuestos);
    List<Repuestos> obtenerRepuestos();
    boolean eliminarRepuestos(int id);
    Repuestos obtenerRepuestos(int id);
}

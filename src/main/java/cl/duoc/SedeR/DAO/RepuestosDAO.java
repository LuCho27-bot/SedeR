package cl.duoc.SedeR.DAO;

import cl.duoc.SedeR.modelo.Repuestos;

import java.util.List;

public class RepuestosDAO implements IRepuestosDAO{
    @Override
    public boolean insertarRepuestos(Repuestos repuestos) {
        return false;
    }

    @Override
    public boolean actualizarRepuestos(Repuestos repuestos) {
        return false;
    }

    @Override
    public List<Repuestos> obtenerRepuestos() {
        return List.of();
    }

    @Override
    public boolean eliminarRepuestos(int id) {
        return false;
    }

    @Override
    public Repuestos obtenerRepuestos(int id) {
        return null;
    }
}

package cl.duoc.SedeR.DAO;

import cl.duoc.SedeR.modelo.Equipos;

import java.util.List;

public class EquiposDAO implements IEquiposDAO {
    @Override
    public boolean agregarEquipos(Equipos equipos) {
        return false;
    }

    @Override
    public Equipos buscarEquipos(int id) {
        return null;
    }

    @Override
    public boolean eliminarEquipos(int id) {
        return false;
    }

    @Override
    public boolean actualizarEquipos(Equipos equipos) {
        return false;
    }

    @Override
    public List<Equipos> obtenerEquipos() {
        return List.of();
    }
}

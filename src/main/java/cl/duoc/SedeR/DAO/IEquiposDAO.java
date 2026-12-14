package cl.duoc.SedeR.DAO;

import cl.duoc.SedeR.modelo.Equipos;
import java.util.List;

public interface IEquiposDAO {
    boolean agregarEquipos(Equipos equipos);

    Equipos buscarEquipos(int id);

    boolean eliminarEquipos(int id);

    boolean actualizarEquipos(Equipos equipos);

    List<Equipos> obtenerEquipos();

}

package cl.duoc.SedeR.repository;

import cl.duoc.SedeR.DAO.EquiposDAO;
import cl.duoc.SedeR.DAO.IEquiposDAO;
import cl.duoc.SedeR.modelo.Equipos;
import java.util.List;

import java.sql.SQLException;


public class EquiposRepository {
    private IEquiposDAO equiposDAO;

    public EquiposRepository() {
        this.equiposDAO = new EquiposDAO();
    }

    public boolean agregarEquipos(Equipos equipos){
        return equiposDAO.agregarEquipos(equipos);
    }

    public Equipos obtenerEquipos(int idEquipos){
        return equiposDAO.buscarEquipos(idEquipos);
    }

    public boolean modificarEquipos(Equipos equipos){
        return equiposDAO.actualizarEquipos(equipos);
    }

    public boolean eliminarEquipos(int idEquipos){
        return equiposDAO.eliminarEquipos(idEquipos);
    }

    public List<Equipos> obtenerEquipos(){
        return equiposDAO.obtenerEquipos();
    }
}

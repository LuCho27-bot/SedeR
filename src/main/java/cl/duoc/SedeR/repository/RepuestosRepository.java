package cl.duoc.SedeR.repository;

import cl.duoc.SedeR.DAO.IRepuestosDAO;
import cl.duoc.SedeR.DAO.RepuestosDAO;
import cl.duoc.SedeR.modelo.Repuestos;
import java.util.List;

public class RepuestosRepository {

    private IRepuestosDAO repuestosDAO;

    public RepuestosRepository(){
        this.repuestosDAO = new RepuestosDAO();
    }

    public boolean agregarRepuesto(Repuestos repuesto){
        return repuestosDAO.insertarRepuestos(repuesto);
    }

    public Repuestos obtenerRepuesto(int codigo){
        return repuestosDAO.obtenerRepuestos(codigo);
    }

    public boolean eliminarRepuesto(int codigo){
        return repuestosDAO.eliminarRepuestos(codigo);
    }

    public List<Repuestos> obtenerRepuestos(){
        return repuestosDAO.obtenerRepuestos();
    }

    public boolean modificarRepuesto(Repuestos repuesto){
        return repuestosDAO.actualizarRepuestos(repuesto);
    }
}

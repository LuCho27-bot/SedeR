package cl.duoc.SedeR.servicio;
import cl.duoc.SedeR.colecciones.RegistrosEquipos;
import cl.duoc.SedeR.colecciones.RegistroRepuestos;
import cl.duoc.SedeR.modelo.Equipos;
import cl.duoc.SedeR.modelo.Repuestos;
import java.util.ArrayList;


public class GestionServicioTecnico {
    private RegistrosEquipos registroEquipos;
    private RegistroRepuestos registroRepuestos;

    //Constructor
    public GestionServicioTecnico() {
        registroEquipos = new RegistrosEquipos();
        registroRepuestos = new RegistroRepuestos();

    }

    //Agregar Equipo
    public void agregarEquipos(Equipos equipo){
        registroEquipos.agregarEquipos(equipo);
    }

    //Agregar Repuestos
    public void agregarRepuesto(Repuestos repuesto){
        registroRepuestos.agregarRepuestos(repuesto);
    }

    //Buscar
    public Equipos buscarEquipo(int codigoEquipo){
       return registroEquipos.buscarEquipo(codigoEquipo);
    }

    public Repuestos buscarRepuesto(int codigo){
       return registroRepuestos.buscarRepuestos(codigo);
    }

    //Modificar
    public boolean modificarEquipo(Equipos equipos){
      return  registroEquipos.modificarEquipo(equipos);
    }

    public boolean modificarRepuesto(int codigo, Repuestos repuestos){
      return  registroRepuestos.modificarRespuestos(codigo, repuestos);
    }

    // Eliminar
    public void eliminarEquipo(int codigoEquipo){
        registroEquipos.eliminarEquipo(codigoEquipo);
    }

    public void eliminarRepuesto(int codigo){
        registroRepuestos.eliminarRepuestos(codigo);
    }

    //Obtener lista de equipos

    public ArrayList<Equipos>obtenerEquipo() {
        return registroEquipos.getListaEquipos();
    }
    public ArrayList<Repuestos>obtenerRepuesto() {
        return registroRepuestos.obtenerRepuestos();
    }

    //Agregar Stock
    public boolean agregarStock(int codigo, int cantidad){
        Repuestos repuestos = registroRepuestos.buscarRepuestos(codigo);

        if (repuestos != null && cantidad > 0){
            repuestos.agregarStock(cantidad);
            return true;
        }
        return false;
    }

    //Descontar Stock
    public boolean descontarStock(int codigo, int cantidad){
        Repuestos repuestos = registroRepuestos.buscarRepuestos(codigo);

        if (repuestos != null && cantidad > 0
                && cantidad <= repuestos.getStock()){
            repuestos.descontarStock(cantidad);
            return true;
        }
        return false;
    }
}


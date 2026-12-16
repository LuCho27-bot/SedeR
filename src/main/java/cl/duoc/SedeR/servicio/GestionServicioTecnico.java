package cl.duoc.SedeR.servicio;
import cl.duoc.SedeR.colecciones.RegistrosEquipos;
import cl.duoc.SedeR.colecciones.RegistroRepuestos;
import cl.duoc.SedeR.modelo.Equipos;
import cl.duoc.SedeR.modelo.Repuestos;
import java.util.ArrayList;
import cl.duoc.SedeR.repository.EquiposRepository;
import cl.duoc.SedeR.repository.RepuestosRepository;


public class GestionServicioTecnico {
    private RegistrosEquipos registroEquipos;
    private RegistroRepuestos registroRepuestos;
    private EquiposRepository equiposRepository;
    private RepuestosRepository repuestosRepository;

    //Constructor
    public GestionServicioTecnico() {
        registroEquipos = new RegistrosEquipos();
        registroRepuestos = new RegistroRepuestos();
        equiposRepository = new EquiposRepository();
        repuestosRepository = new RepuestosRepository();

    }

    //Agregar Equipo
    public void agregarEquipos(Equipos equipo){

        equiposRepository.agregarEquipos(equipo);
    }

    //Agregar Repuestos
    public void agregarRepuesto(Repuestos repuesto){
        repuestosRepository.agregarRepuesto(repuesto);
    }

    //Buscar
    public Equipos buscarEquipo(int codigoEquipo){
       return equiposRepository.obtenerEquipos(codigoEquipo);
    }

    public Repuestos buscarRepuesto(int codigo){
       return repuestosRepository.obtenerRepuesto(codigo);
    }

    //Modificar
    public boolean modificarEquipo(Equipos equipos){
      return  equiposRepository.modificarEquipos(equipos);
    }

    public boolean modificarRepuesto(int codigo, Repuestos repuestos){
      if (codigo != repuestos.getCodigo()){
          return false;
      }
      return repuestosRepository.modificarRepuesto(repuestos);
    }

    // Eliminar
    public void eliminarEquipo(int codigoEquipo){
        equiposRepository.eliminarEquipos(codigoEquipo);
    }

    public void eliminarRepuesto(int codigo){
        repuestosRepository.eliminarRepuesto(codigo);
    }

    //Obtener lista de equipos

    public ArrayList<Equipos>obtenerEquipo() {
        return new ArrayList<>(equiposRepository.obtenerEquipos());
    }
    public ArrayList<Repuestos>obtenerRepuesto() {
        return new ArrayList<>(repuestosRepository.obtenerRepuestos());
    }

    //Agregar Stock
    public boolean agregarStock(int codigo, int cantidad){
        Repuestos repuestos = repuestosRepository.obtenerRepuesto(codigo);

        if (repuestos != null && cantidad > 0){
            repuestos.agregarStock(cantidad);
            return repuestosRepository.modificarRepuesto(repuestos);
        }
        return false;
    }

    //Descontar Stock
    public boolean descontarStock(int codigo, int cantidad){
        Repuestos repuestos = repuestosRepository.obtenerRepuesto(codigo);

        if (repuestos != null && cantidad > 0
                && cantidad <= repuestos.getStock()){
            repuestos.descontarStock(cantidad);
            return repuestosRepository.modificarRepuesto(repuestos);
        }
        return false;
    }
}


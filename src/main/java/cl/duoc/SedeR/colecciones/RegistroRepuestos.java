package cl.duoc.SedeR.colecciones;

import cl.duoc.SedeR.modelo.Repuestos;
import java.util.ArrayList;


public class RegistroRepuestos{
    private ArrayList<Repuestos> listaRepuestos;

    //Constructor
    public RegistroRepuestos(){
        listaRepuestos = new ArrayList<>();
    }

    //Agregar
    public void agregarRepuestos(Repuestos repuestos){
        Repuestos existente = buscarRepuestos(repuestos.getCodigo());
        if (existente != null){
            existente.agregarStock(repuestos.getStock());
        }else{
            listaRepuestos.add(repuestos);
        }
    }

    //Buscar
    public Repuestos buscarRepuestos(int codigo){
        for(Repuestos repuesto : listaRepuestos){
            if(repuesto.getCodigo() == codigo){
                return repuesto;
            }


        }
        return null;
    }

    //Eliminar
    public void eliminarRepuestos(int codigo){
        Repuestos repuestos = buscarRepuestos(codigo);

        if(repuestos != null){
            listaRepuestos.remove(repuestos);
            System.out.println("Repuesto eliminado con el codigo: " + codigo);
        }else{
            System.out.println("No existe el repuesto con el codigo: " + codigo);
        }
    }
    //Lista
    public void listarRepuestos(){
        if (!listaRepuestos.isEmpty()) {
            for (Repuestos repuesto : listaRepuestos)
                System.out.println(repuesto);
        }else{
            System.out.println("No se han registrado repuestos todabia");
        }
    }

    public ArrayList<Repuestos> obtenerRepuestos  () {
        return new ArrayList<>(listaRepuestos);
    }

    //Modificar Repuesto
    public boolean modificarRespuestos(int codigo, Repuestos repuesto){
        Repuestos repuestos = buscarRepuestos(codigo);
        if(repuestos != null){
            repuestos.setNombre(repuesto.getNombre());
            repuestos.setMarca(repuesto.getMarca());
            repuestos.setStock(repuesto.getStock());
            repuestos.setValor(repuesto.getValor());
            return true;
        }
        return false;
    }
}

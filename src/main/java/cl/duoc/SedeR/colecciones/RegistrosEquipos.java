package cl.duoc.SedeR.colecciones;

import cl.duoc.SedeR.modelo.Equipos;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class RegistrosEquipos {
    private ArrayList<Equipos>listaEquipos;

    //Constructor
    public RegistrosEquipos() {
        listaEquipos = new ArrayList<>();
    }

    //Agregar
    public void agregarEquipos(Equipos equipos){
        if(!listaEquipos.contains(equipos)){
            listaEquipos.add(equipos);
        }else{
            System.out.println("El equipos ya existe");
        }
    }

    //codigo
    public boolean existirCodigo(int codigoEquipo){
        for (Equipos equipos : listaEquipos){
            if (equipos.getCodigoEquipo() == codigoEquipo) {
                return true;
            }
        }

        return false;
    }

    //Buscar
    public Equipos buscarEquipo(int codigoEquipo){
        for(Equipos equipos : listaEquipos){
            if (equipos.getCodigoEquipo() == codigoEquipo) {
                return equipos;
            }
        }
        return null;
    }


    //Eliminar


    public void eliminarEquipo(int codigoEquipo) {
        Equipos equipos = buscarEquipo(codigoEquipo);

        if(equipos!=null){
            listaEquipos.remove(equipos);
            System.out.println("Equipo eliminado");
        }else {
            System.out.println("Equipo no encontrado");
        }

    }

    //Lista
    public void listarEquipos() {
        if (!listaEquipos.isEmpty()) {
            for (Equipos equipos : listaEquipos) {
                System.out.println(equipos);
            }
        }else{
            System.out.println("No se han registrado equipos todabia");
        }
    }



}

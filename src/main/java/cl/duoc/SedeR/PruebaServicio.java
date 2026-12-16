package cl.duoc.SedeR;
import cl.duoc.SedeR.modelo.Repuestos;
import cl.duoc.SedeR.servicio.GestionServicioTecnico;
import cl.duoc.SedeR.modelo.Equipos;


public class PruebaServicio {
    public static void main (String[] args) {
        GestionServicioTecnico servicio = new GestionServicioTecnico();
        Repuestos repuestos =
                new Repuestos("RAM", "Kingston", 101, 10, 25000);

        servicio.agregarRepuesto(repuestos);
        servicio.agregarStock(101, 5);
        servicio.descontarStock(101, 3);
        System.out.println(servicio.obtenerRepuesto());


        //Prueba de equipo
        Equipos equipo = new Equipos(
                "notebook",
                "Asus",
                "TUF Gaming F15",
                201,
                32,
                "SSD",
                2000,
                "Intel core i5",
                "GTX 1650",
                "no enciende",
                false
        );

        servicio.agregarEquipos(equipo);

        System.out.println(servicio.obtenerEquipo());

        //Prueba Buscar equipos
        System.out.println("Equipo encontrado");
        System.out.println(servicio.buscarEquipo(201));

        //Prueba buscar repuestos
        System.out.println("Repuesto encontrado");
        System.out.println(servicio.buscarRepuesto(101));

        //Prueba modificar equipo
        equipo.setRam(64);
        equipo.setFalla("pantalla dañada");

        servicio.modificarEquipo(equipo);

        System.out.println("Equipo modificado");
        System.out.println(servicio.buscarEquipo(201));

        //Prueba modificar repuestos

        Repuestos nuevoRepuesto = new Repuestos(
                "Ram",
                "Kingston",
                101,
                20,
                30000
        );
        servicio.modificarRepuesto(101, nuevoRepuesto);
        System.out.println("Repuesto modificado");
        System.out.println(servicio.buscarRepuesto(101));


        //Prueba eliminar equipo
        //servicio.eliminarEquipo(201);

        System.out.println("Repuesto eliminado");
        System.out.println(servicio.obtenerEquipo());

        //Prueba eliminar repuestos
        //servicio.eliminarRepuesto(101);

        System.out.println("Repuesto eliminado");
        System.out.println(servicio.obtenerRepuesto());

    }
}

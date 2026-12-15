package cl.duoc.SedeR.DAO;

import cl.duoc.SedeR.modelo.Equipos;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import cl.duoc.SedeR.conexion.ConexionBD;

public class EquiposDAO implements IEquiposDAO {
    @Override
    public boolean agregarEquipos(Equipos equipos) {
        String sql =  "INSERT INTO equipos "
                + "(codigo_equipo, nombre, marca, modelo, ram, "
                + "disco_duro, tipo_disco, cpu, gpu, falla, estado)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try{
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, equipos.getCodigoEquipo());
            ps.setString(2, equipos.getNombre());
            ps.setString(3, equipos.getMarca());
            ps.setString(4, equipos.getModelo());
            ps.setInt(5, equipos.getRam());
            ps.setInt(6, equipos.getDiscoDuro());
            ps.setString(7, equipos.getTipoDisco());
            ps.setString(8,equipos.getCpu());
            ps.setString(9,equipos.getGpu());
            ps.setString(10,equipos.getFalla());
            ps.setBoolean(11,equipos.isEstado());

            int filas = ps.executeUpdate();

            ps.close();
            conn.close();

            return filas > 0;
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    @Override
    public Equipos buscarEquipos(int codigoEquipo) {
        String sql = "select * from equipos where codigo_equipo = ?";
        try{
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,codigoEquipo);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                String nombre = rs.getString("nombre");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int ram = rs.getInt("ram");
                int discoDuro = rs.getInt("disco_duro");
                String tipoDisco = rs.getString("tipo_disco");
                String cpu = rs.getString("cpu");
                String gpu = rs.getString("gpu");
                String falla = rs.getString("falla");
                boolean estado = rs.getBoolean("estado");

                Equipos equipos = new Equipos(
                        nombre, marca, modelo, codigoEquipo,
                        ram, tipoDisco, discoDuro,
                        cpu, gpu, falla, estado);
                return equipos;
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean eliminarEquipos(int id) {
        String sql = "delete from equipos where codigo_equipo = ?";
        try{
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,id);
            int filas = ps.executeUpdate();
            ps.close();
            conn.close();
            return filas > 0;

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean actualizarEquipos(Equipos equipos) {
        String sql = "UPDATE equipos SET  " +
                "nombre = ?, marca = ?, modelo = ?, ram = ?, " +
                "disco_duro = ?, tipo_disco = ?," +
                "cpu = ?, gpu = ?, falla = ? , estado = ?" +
                " WHERE codigo_equipo = ?";
        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, equipos.getNombre());
            ps.setString(2, equipos.getMarca());
            ps.setString(3, equipos.getModelo());
            ps.setInt(4, equipos.getRam());
            ps.setInt(5, equipos.getDiscoDuro());
            ps.setString(6, equipos.getTipoDisco());
            ps.setString(7, equipos.getCpu());
            ps.setString(8, equipos.getGpu());
            ps.setString(9, equipos.getFalla());
            ps.setBoolean(10, equipos.isEstado());
            ps.setInt(11, equipos.getCodigoEquipo());
            int filas = ps.executeUpdate();
            ps.close();
            conn.close();
            return filas > 0;



        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    @Override
    public List<Equipos> obtenerEquipos() {
        List<Equipos> equipos = new ArrayList<>();
        String sql = "select * from equipos";

        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int codigoEquipo = rs.getInt("codigo_equipo");
                int ram = rs.getInt("ram");
                int discoDuro = rs.getInt("disco_duro");
                String tipoDisco = rs.getString("tipo_disco");
                String cpu = rs.getString("cpu");
                String gpu = rs.getString("gpu");
                String falla = rs.getString("falla");
                boolean estado = rs.getBoolean("estado");
                Equipos equipo = new Equipos(nombre, marca, modelo, codigoEquipo,
                       ram, tipoDisco, discoDuro, cpu, gpu, falla, estado);
                equipos.add(equipo);
            }
            rs.close();
            ps.close();
            conn.close();


        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return equipos;
    }
}

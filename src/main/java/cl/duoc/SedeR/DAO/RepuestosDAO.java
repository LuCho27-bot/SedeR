package cl.duoc.SedeR.DAO;

import cl.duoc.SedeR.modelo.Repuestos;
import cl.duoc.SedeR.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepuestosDAO implements IRepuestosDAO{
    @Override
    public boolean insertarRepuestos(Repuestos repuestos) {
        String sql = "INSERT INTO repuestos "
                +"(codigo, nombre, marca, stock, valor) "
                +"VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, repuestos.getCodigo());
            ps.setString(2, repuestos.getNombre());
            ps.setString(3, repuestos.getMarca());
            ps.setInt(4, repuestos.getStock());
            ps.setInt(5, repuestos.getValor());

            int filas = ps.executeUpdate();
            ps.close();
            conn.close();
            return filas>0;

        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean actualizarRepuestos(Repuestos repuestos) {
        String sql = "UPDATE repuestos SET "
                +"nombre = ?, marca = ?, stock = ?, valor = ? "
                +"WHERE codigo = ?";
        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, repuestos.getNombre());
            ps.setString(2, repuestos.getMarca());
            ps.setInt(3, repuestos.getStock());
            ps.setInt(4, repuestos.getValor());
            ps.setInt(5, repuestos.getCodigo());
            int filas = ps.executeUpdate();
            ps.close();
            conn.close();
            return filas>0;

        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public List<Repuestos> obtenerRepuestos() {
        List<Repuestos> repuestos = new ArrayList<>();
        String sql = "SELECT * FROM repuestos";
        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String marca = rs.getString("marca");
                int codigo = rs.getInt("codigo");
                int stock = rs.getInt("stock");
                int valor = rs.getInt("valor");

                Repuestos repuesto = new Repuestos(
                        nombre, marca, codigo, stock, valor);

                repuestos.add(repuesto);
            }
            rs.close();
            ps.close();
            conn.close();

        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return repuestos;
    }

    @Override
    public boolean eliminarRepuestos(int id) {
        String sql = "DELETE FROM repuestos WHERE codigo=?";
        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,id);
            int filas = ps.executeUpdate();

            ps.close();
            conn.close();
            return filas > 0;
        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public Repuestos obtenerRepuestos(int id) {
        String sql = "SELECT * FROM repuestos WHERE codigo = ?";
        try {
            Connection conn = ConexionBD.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String nombre = rs.getString("nombre");
                String marca = rs.getString("marca");
                int stock = rs.getInt("stock");
                int valor = rs.getInt("valor");

                Repuestos repuestos = new Repuestos(nombre, marca, id,
                        stock, valor);

                rs.close();
                ps.close();
                conn.close();

                return repuestos;
            }

            rs.close();
            ps.close();
            conn.close();

        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}

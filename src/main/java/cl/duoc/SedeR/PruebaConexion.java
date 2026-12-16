package cl.duoc.SedeR;

import cl.duoc.SedeR.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args){

       try (Connection conn = ConexionBD.getConnection()){
           System.out.println("conexion existosa");
       } catch (SQLException e) {
           System.out.println("Error de conexion");
           System.out.println(e.getMessage());
       }
    }
}

package cl.duoc.SedeR.conexion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/SedeR";
    private static final String USUARIO = "root";
    private static final String CONTRASEÑA = "Boolean";


    public static Connection getConnection() throws SQLException {
        Connection conn = null;
        conn = DriverManager.getConnection(
                URL, USUARIO, CONTRASEÑA);
        return conn;
    }
}

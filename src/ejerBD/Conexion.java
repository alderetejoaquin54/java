package ejerBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexion JDBC con la base de datos MySQL "escuela".
 */
public class Conexion {

    public static final String URL = "jdbc:mysql://localhost:3306/escuela";
    public static final String USUARIO = "root";
    public static final String CONTRASENA = "";

    private Conexion() {
        // Clase utilitaria; usar getConnection().
    }

    /**
     * Abre y devuelve una conexion activa a la base de datos, o null si falla.
     */
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontro el driver JDBC de MySQL (" + e.getMessage() + ")");
        } catch (SQLException e) {
            System.out.println("Error de conexion a la base de datos: " + e.getMessage());
        }
        return null;
    }
}

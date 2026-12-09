package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Consulta y muestra los registros de la tabla alumno.
 */
public class Leer {

    /**
     * Lista todos los alumnos ordenados por id.
     */
    public static void leerTabla() {
        String consulta = "SELECT id, nombre, apellido, edad FROM alumno ORDER BY id";

        try (Connection conexion = Conexion.getConnection()) {
            if (conexion == null) {
                return;
            }

            try (PreparedStatement ps = conexion.prepareStatement(consulta);
                 ResultSet rs = ps.executeQuery()) {

                boolean hayRegistros = false;
                while (rs.next()) {
                    hayRegistros = true;
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Nombre: " + rs.getString("nombre"));
                    System.out.println("Apellido: " + rs.getString("apellido"));
                    System.out.println("Edad: " + rs.getInt("edad"));
                    System.out.println("--------------------");
                }

                if (!hayRegistros) {
                    System.out.println("No existen registros.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al leer alumnos: " + e.getMessage());
        }
    }
}

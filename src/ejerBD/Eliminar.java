package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Permite buscar y eliminar un alumno de la base de datos.
 */
public class Eliminar {

    /**
     * Solicita el ID de un alumno, muestra sus datos, pide confirmacion y lo elimina.
     */
    public static void eli() {
        String consultaBusqueda = "SELECT id, nombre, apellido, edad FROM alumno WHERE id = ?";
        String consultaEliminacion = "DELETE FROM alumno WHERE id = ?";

        do {
            int id = Principal.leerEntero("Ingrese el ID del alumno a eliminar:");

            try (Connection conexion = Conexion.getConnection()) {
                if (conexion == null) {
                    return;
                }

                try (PreparedStatement psBuscar = conexion.prepareStatement(consultaBusqueda)) {
                    psBuscar.setInt(1, id);

                    try (ResultSet rs = psBuscar.executeQuery()) {
                        if (!rs.next()) {
                            System.out.println("No existe el registro.");
                            continue;
                        }

                        System.out.println("ID: " + rs.getInt("id"));
                        System.out.println("Nombre: " + rs.getString("nombre"));
                        System.out.println("Apellido: " + rs.getString("apellido"));
                        System.out.println("Edad: " + rs.getInt("edad"));
                    }
                }

                if (!Principal.leerConfirmacion("¿Confirma que desea eliminar este alumno? (S/N):")) {
                    System.out.println("Eliminacion cancelada.");
                    continue;
                }

                try (PreparedStatement psEliminar = conexion.prepareStatement(consultaEliminacion)) {
                    psEliminar.setInt(1, id);
                    int resultado = psEliminar.executeUpdate();
                    if (resultado > 0) {
                        System.out.println("Alumno eliminado con exito.");
                    } else {
                        System.out.println("No se pudo eliminar el registro.");
                    }
                }
            } catch (SQLException e) {
                System.out.println("Error al eliminar alumno: " + e.getMessage());
            }
        } while (Principal.leerConfirmacion("¿Desea eliminar otro alumno? (S/N):"));
    }
}

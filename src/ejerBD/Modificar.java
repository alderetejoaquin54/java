package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Permite buscar y actualizar los datos de un alumno existente.
 */
public class Modificar {

    /**
     * Solicita el ID de un alumno y, si existe, actualiza nombre, apellido y edad.
     */
    public static void mod() {
        int id = Principal.leerEntero("Ingrese el ID del alumno a modificar:");
        String consultaBusqueda = "SELECT id, nombre, apellido, edad FROM alumno WHERE id = ?";
        String consultaActualizacion = "UPDATE alumno SET nombre = ?, apellido = ?, edad = ? WHERE id = ?";

        try (Connection conexion = Conexion.getConnection()) {
            if (conexion == null) {
                return;
            }

            try (PreparedStatement psBuscar = conexion.prepareStatement(consultaBusqueda)) {
                psBuscar.setInt(1, id);

                try (ResultSet rs = psBuscar.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("No existe el registro.");
                        return;
                    }

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Nombre actual: " + rs.getString("nombre"));
                    System.out.println("Apellido actual: " + rs.getString("apellido"));
                    System.out.println("Edad actual: " + rs.getInt("edad"));
                }
            }

            String nombre = Principal.leerTexto("Nuevo nombre:");
            String apellido = Principal.leerTexto("Nuevo apellido:");
            int edad = Principal.leerEdad("Nueva edad:");

            try (PreparedStatement psActualizar = conexion.prepareStatement(consultaActualizacion)) {
                psActualizar.setString(1, nombre);
                psActualizar.setString(2, apellido);
                psActualizar.setInt(3, edad);
                psActualizar.setInt(4, id);

                int filas = psActualizar.executeUpdate();
                if (filas > 0) {
                    System.out.println("Registro modificado con exito.");
                } else {
                    System.out.println("No se pudo modificar el registro.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al modificar alumno: " + e.getMessage());
        }
    }
}

package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Permite registrar nuevos alumnos en la base de datos.
 */
public class Insertar {

    /**
     * Solicita nombre, apellido y edad por consola e inserta nuevos alumnos.
     */
    public static void ins() {
        String consulta = "INSERT INTO alumno (nombre, apellido, edad) VALUES (?, ?, ?)";

        do {
            System.out.println("--- Ingresar nuevo alumno ---");
            String nombre = Principal.leerTexto("Nombre:");
            String apellido = Principal.leerTexto("Apellido:");
            int edad = Principal.leerEdad("Edad:");

            try (Connection conexion = Conexion.getConnection()) {
                if (conexion == null) {
                    return;
                }

                try (PreparedStatement ps = conexion.prepareStatement(consulta, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, nombre);
                    ps.setString(2, apellido);
                    ps.setInt(3, edad);

                    int resultado = ps.executeUpdate();
                    if (resultado > 0) {
                        try (ResultSet keys = ps.getGeneratedKeys()) {
                            if (keys.next()) {
                                System.out.println("Alumno registrado con exito (ID: " + keys.getInt(1) + ").");
                            } else {
                                System.out.println("Alumno registrado con exito.");
                            }
                        }
                    } else {
                        System.out.println("No se pudo registrar el alumno.");
                    }
                }
            } catch (SQLException e) {
                System.out.println("Error al insertar alumno: " + e.getMessage());
            }
        } while (Principal.leerConfirmacion("¿Desea agregar otro alumno? (S/N):"));
    }
}

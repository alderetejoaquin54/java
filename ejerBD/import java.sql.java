import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class GestionAlumnos {

    public static final String URL = "jdbc:mysql://localhost:3306/escuela";
    public static final String usuario = "root";
    public static final String contraseña = "";

    static Scanner teclado = new Scanner(System.in);

    // METODO PARA CONECTAR A LA BASE DE DATOS
    public static Connection getConnection() {
        Connection conexion = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, usuario, contraseña);

        } catch (Exception e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }

        return conexion;
    }

    // METODO PARA LEER LA TABLA
    public static void leerTabla() {

        String consulta = "SELECT * FROM alumno";

        try {
            Connection conexion = getConnection();

            if (conexion == null) {
                return;
            }

            PreparedStatement ps = conexion.prepareStatement(consulta);
            ResultSet rs = ps.executeQuery();

            boolean band = false;

            while (rs.next()) {

                band = true;

                System.out.println("Codigo: " + rs.getInt("codigo"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellido: " + rs.getString("apellido"));
                System.out.println("----------------------");
            }

            if (!band) {
                System.out.println("La tabla esta vacia");
            }

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // METODO PARA MODIFICAR UN ALUMNO
    public static void mod() {

        try {
            Connection conexion = getConnection();

            if (conexion == null) {
                return;
            }

            System.out.println("Ingrese el codigo del alumno:");
            int codigo = teclado.nextInt();

            String consulta = "SELECT * FROM alumno WHERE codigo = ?";

            PreparedStatement ps = conexion.prepareStatement(consulta);
            ps.setInt(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Nombre actual: " + rs.getString("nombre"));
                System.out.println("Apellido actual: " + rs.getString("apellido"));

                teclado.nextLine();

                System.out.println("Ingrese el nuevo nombre:");
                String nombre = teclado.nextLine();

                System.out.println("Ingrese el nuevo apellido:");
                String apellido = teclado.nextLine();

                String actualizar = "UPDATE alumno SET nombre = ?, apellido = ? WHERE codigo = ?";

                PreparedStatement ps2 = conexion.prepareStatement(actualizar);

                ps2.setString(1, nombre);
                ps2.setString(2, apellido);
                ps2.setInt(3, codigo);

                ps2.executeUpdate();

                System.out.println("Alumno modificado correctamente");

                ps2.close();

            } else {
                System.out.println("No existe el registro");
            }

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // METODO PARA INSERTAR UN ALUMNO
    public static void insertar() {

        try {
            Connection conexion = getConnection();

            if (conexion == null) {
                return;
            }

            System.out.println("Ingrese el codigo:");
            int codigo = teclado.nextInt();

            teclado.nextLine();

            System.out.println("Ingrese el nombre:");
            String nombre = teclado.nextLine();

            System.out.println("Ingrese el apellido:");
            String apellido = teclado.nextLine();

            String consulta = "INSERT INTO alumno VALUES (?, ?, ?)";

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setInt(1, codigo);
            ps.setString(2, nombre);
            ps.setString(3, apellido);

            ps.executeUpdate();

            System.out.println("Alumno insertado correctamente");

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // METODO PARA ELIMINAR UN ALUMNO
    public static void eliminar() {

        try {
            Connection conexion = getConnection();

            if (conexion == null) {
                return;
            }

            System.out.println("Ingrese el codigo del alumno:");
            int codigo = teclado.nextInt();

            String consulta = "DELETE FROM alumno WHERE codigo = ?";

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setInt(1, codigo);

            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                System.out.println("Alumno eliminado correctamente");
            } else {
                System.out.println("No existe el registro");
            }

            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // MENU PRINCIPAL
    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n--- MENU ALUMNOS ---");
            System.out.println("1 - Leer tabla");
            System.out.println("2 - Modificar alumno");
            System.out.println("3 - Insertar alumno");
            System.out.println("4 - Eliminar alumno");
            System.out.println("5 - Salir");
            System.out.println("Ingrese una opcion:");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    leerTabla();
                    break;

                case 2:
                    mod();
                    break;

                case 3:
                    insertar();
                    break;

                case 4:
                    eliminar();
                    break;

                case 5:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 5);
    }
}
CREATE DATABASE escuela;

USE escuela;

CREATE TABLE alumno (
    codigo INT PRIMARY KEY,
    nombre VARCHAR(50),
    apellido VARCHAR(50)
);
package ejerBD;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static final String URL = "jdbc:mysql://localhost:3306/escuela";
    public static final String usuario = "root";
    public static final String contraseña = "";

    public Connection getConnection() {

        Connection conexion = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, usuario, contraseña);

            System.out.println("Conexion exitosa");

        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }

        return conexion;
    }
}
package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Leer {

    PreparedStatement ps;
    ResultSet rs;

    public void leerTabla() {

        try {
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            ps = conexion.prepareStatement("SELECT * FROM alumno");

            rs = ps.executeQuery();

            int band = 0;

            while (rs.next()) {

                band = 1;

                System.out.println("Codigo: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellido: " + rs.getString("apellido"));
                System.out.println("Edad: " + rs.getInt("edad"));

                System.out.println("--------------------");
            }

            if (band == 0) {
                System.out.println("La tabla esta vacia");
            }

            conexion.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
    }
}
package ejerBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Modificar {

    PreparedStatement ps;
    ResultSet rs;

    public void mod() {

        try {
            Conexion con = new Conexion();
            Connection conexion = con.getConnection();

            System.out.println("Ingrese el codigo del alumno:");
            int id = Principal.teclado.nextInt();

            ps = conexion.prepareStatement(
                "SELECT * FROM alumno WHERE id = ?"
            );

            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellido: " + rs.getString("apellido"));
                System.out.println("Edad: " + rs.getInt("edad"));

                Principal.teclado.nextLine();

                System.out.println("Ingrese el nuevo nombre:");
                String nombre = Principal.teclado.nextLine();

                System.out.println("Ingrese el nuevo apellido:");
                String apellido = Principal.teclado.nextLine();

                System.out.println("Ingrese la nueva edad:");
                int edad = Principal.teclado.nextInt();

                ps = conexion.prepareStatement(
                    "UPDATE alumno SET nombre = ?, apellido = ?, edad = ? WHERE id = ?"
                );

                ps.setString(1, nombre);
                ps.setString(2, apellido);
                ps.setInt(3, edad);
                ps.setInt(4, id);

                ps.executeUpdate();

                System.out.println("Alumno modificado correctamente");

            } else {
                System.out.println("No existe el registro");
            }

            conexion.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
    }
}
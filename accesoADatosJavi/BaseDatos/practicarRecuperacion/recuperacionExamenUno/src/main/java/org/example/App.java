package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) throws Exception {
        String urlConnection = "jdbc:mysql://51.48.4.228:3306/basededatos_DAM";
        String user = "alumno";
        String password = "123456";

        String sql = "SELECT * FROM alumnos";

        try {
            Connection conexion = DriverManager.getConnection(urlConnection, user, password);
            PreparedStatement preparedStatement = conexion.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String nombre = resultSet.getString("nombre");
                int edad = resultSet.getInt("edad");
                String curso = resultSet.getString("curso");

                System.out.println("ID: " + id);
                System.out.println("Nombre: " + nombre);
                System.out.println("Edad: " + edad);
                System.out.println("Curso: " + curso);
            }
        } catch (SQLException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}

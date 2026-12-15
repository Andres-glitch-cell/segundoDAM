
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        String urlConnection = "jdbc:mysql://51.48.4.228:3306/EXAMEN_ALQUILERES";
        String user = "alumno";
        String password = "123456";

        try {
            Scanner sc = new Scanner(System.in);
            Connection conexion = DriverManager.getConnection(urlConnection, user, password);

            System.out.println("Conexión realizada correctamente.");


        } catch (Exception e) {
            System.out.println("Error al conectar o trabajar con la base de datos.");
            System.err.println(e);
        }
    }
}

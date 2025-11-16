package bestcoffe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD { 
     private static  String producto;
    private static final String URL = "jdbc:mariadb://localhost:3308/producto";
    private static final String USUARIO = "root"; // O tu usuario de MySQL
    private static final String CLAVE = "jose123"; // Cambia tucontraseña!


    public static Connection getConnection() {
        Connection conexion = null;
        try {
          
            Class.forName("org.mariadb.jdbc.Driver");
            
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("Conexión exitosa a la base de datos.");
        } catch (ClassNotFoundException ex) {
            System.err.println("coneccion de base erronea");
        } catch (SQLException ex) {
            System.err.println("Error de conexión SQL: " + ex.getMessage());
            
        }
        return conexion;
    }
}

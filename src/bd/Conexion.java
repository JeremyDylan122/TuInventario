
package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Jeremy
 */
public class Conexion {
    
     // ? Cambia SOLO estos valores si te mueves de máquina o de BD
    private static final String URL = "jdbc:mysql://db.zenythcore.com:3301/toshop_db";
    private static final String USER = "toshop_service";
    private static final String PASSWORD = "ZHGD{f5W_6o-rl==#8";

    // Cargamos el driver UNA sola vez
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver MySQL cargado correctamente.");
        } catch (ClassNotFoundException e) {
            System.out.println("Error al cargar el driver de MySQL: " + e.getMessage());
        }
    }
    
    
    
     public Connection obtenerConexion() {

        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("===================================");
            System.out.println("Conexión a BD TuInventario exitosa.");
            System.out.println("===================================");
        } catch (SQLException e) {
            System.out.println("===================================");
            System.out.println("Error al conectar a la BD: " + e.getMessage());
            System.out.println("===================================");
        }

        return conexion;
    }
    
    
}

package CLASES;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class CONEXION {
    Connection conectar;
    
    String usuario="root";
    String contraseña="1234";
    String bd=" SISTEMA_INVENTARI1";
    String ip="localhost";
    String puerto="3306";
    
    String cadena = "jdbc:mysql://"+ip+":"+puerto+"/"+bd;
    
    public Connection estableceConexion(){
    
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena,usuario,contraseña);
            
            //JOptionPane.showMessageDialog(null,"Se conectó correcta a la Base de DATOS");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Problemas en la conexion"+ e.toString());
        }
        return conectar;
    }
    
    public static void main(String[] args) {
        CONEXION conexion = new CONEXION();
        Connection conn = conexion.estableceConexion();
        if (conn != null) {
           
            System.out.println("Conexión exitosa");
            // Puedes realizar más operaciones con la conexión aquí si es necesario
        } else {
            System.out.println("La conexión no se pudo establecer");
        }
    }
}

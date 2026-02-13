
package CLASES;


import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class CUSUARIO {
         private String  id;
    private String nombreUsuario;
    private String contraseña;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    

    

    

    public void InsertarUsuario(JTextField NOM_USUARIO, JTextField CONTRASEÑA) {
          
        setNombreUsuario(NOM_USUARIO.getText());
      
    setContraseña(CONTRASEÑA.getText());

        CONEXION objetoConexion = new CONEXION();
        String consulta = "insert into Usuarios(ingresoUsuario,ingresoContraseña)values(?,?);";
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
         
            cs.setString(1, getNombreUsuario());
            cs.setString(2, getContraseña());
            cs.execute();

            JOptionPane.showMessageDialog(null, "Se insertó el nuevo usuario");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se insertó el nuevo usuario" + e.toString());
        }
    }

    public void MonstrarUsuario(JTable paraTablaUsua) {
        CONEXION objetoConexion = new CONEXION();
        DefaultTableModel modelo = new DefaultTableModel();

        TableRowSorter<TableModel> OrdenarTabla = new TableRowSorter<>(modelo);
        paraTablaUsua.setRowSorter(OrdenarTabla);

        modelo.addColumn("Id");
        modelo.addColumn("Nombre de Usuario");
        modelo.addColumn("Contraseña");
        paraTablaUsua.setModel(modelo);

        String sql = "select * from Usuarios;";
        String[] datos = new String[3];

        try {
            java.sql.Statement ps = objetoConexion.estableceConexion().createStatement();
            ResultSet rs = ps.executeQuery(sql);

            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                modelo.addRow(datos);
            }

            paraTablaUsua.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros" + e.toString());
        }
    }
    
    public void SeleccionarUsuario(JTable paraTablaUsua,JTextField Id,JTextField paranomU, JTextField paraContra){
        
        
        try {
            
         int fila = paraTablaUsua.getSelectedRow();
          if(fila>=0){
              Id.setText(paraTablaUsua.getValueAt(fila, 0).toString());
              paranomU.setText(paraTablaUsua.getValueAt(fila, 1).toString());
              paraContra.setText(paraTablaUsua.getValueAt(fila, 2).toString());
          }
          else {
              JOptionPane.showMessageDialog(null," fila no seleccionada");
          }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null," error  de selccionarn error"+e.toString());
        }
        
    }
    
    public void ModificarUsuario(JTextField paraId, JTextField paranomU, JTextField paraContra) {
    int id = Integer.parseInt(paraId.getText());
    String nombreUsuario = paranomU.getText();
    String contraseña = paraContra.getText();
    
    CONEXION objetoConexion = new CONEXION();
    String consulta = "UPDATE Usuarios SET ingresoUsuario=?, ingresoContraseña=? WHERE id=?";
    
    try {
        CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
        cs.setString(1, nombreUsuario);
        cs.setString(2, contraseña);
        cs.setInt(3, id);
        cs.executeUpdate();
        
        JOptionPane.showMessageDialog(null, "Modificación exitosa");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
    }
}

    public void EliminarUsuario(JTextField paraId, JTextField paranomU, JTextField paraContra) {
    int id = Integer.parseInt(paraId.getText());
    CONEXION objetoConexion = new CONEXION();
    String consulta = "DELETE FROM Usuarios WHERE id = ?";
    
    try {
        CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
        cs.setInt(1, id);
        cs.execute();
        
        JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "No se puede eliminar: " + e.toString());
    }
}
    
  



    public void modificar_contraseña__olvidada(JTextField paraId, JTextField paranomU, JPasswordField paraContraActual, JPasswordField paraContraNueva) {
        int id = Integer.parseInt(paraId.getText());
        String nombreUsuario = paranomU.getText();
        String contraseñaActual = new String(paraContraActual.getPassword());
        String contraseñaNueva = new String(paraContraNueva.getPassword());

        // Aquí va tu conexión a la base de datos
        CONEXION objetoConexion = new CONEXION();
        String consulta = "UPDATE Usuarios SET ingresoUsuario=?, ingresoContraseña=? WHERE id=? AND ingresoContraseña=?";

        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setString(1, nombreUsuario);
            cs.setString(2, contraseñaNueva);
            cs.setInt(3, id);
            cs.setString(4, contraseñaActual);
            int filasAfectadas = cs.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Modificación exitosa");
            } else {
                JOptionPane.showMessageDialog(null, "La contraseña actual no coincide. No se pudo modificar.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
        }
    }
}


    

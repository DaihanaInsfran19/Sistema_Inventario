
package CLASES;

import javax.swing.JTable;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.sql.CallableStatement;
import java.sql.SQLException;

public class EMPLEADOS extends CONEXION {
    private int idEmpleado;
    private String nombreEmpleado;
    private String apellidoEmpleado;
    private String cedulaEmpleado;
    private String celularEmpleado;
    private String correoEmpleado;
    private String direccionEmpleado;
    
   

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getApellidoEmpleado() {
        return apellidoEmpleado;
    }

    public void setApellidoEmpleado(String apellidoEmpleado) {
        this.apellidoEmpleado = apellidoEmpleado;
    }

    public String getCedulaEmpleado() {
        return cedulaEmpleado;
    }

    public void setCedulaEmpleado(String cedulaEmpleado) {
        this.cedulaEmpleado = cedulaEmpleado;
    }

    public String getCelularEmpleado() {
        return celularEmpleado;
    }

    public void setCelularEmpleado(String celularEmpleado) {
        this.celularEmpleado = celularEmpleado;
    }

    public String getCorreoEmpleado() {
        return correoEmpleado;
    }

    public void setCorreoEmpleado(String correoEmpleado) {
        this.correoEmpleado = correoEmpleado;
    }

    public String getDireccionEmpleado() {
        return direccionEmpleado;
    }

    public void setDireccionEmpleado(String direccionEmpleado) {
        this.direccionEmpleado = direccionEmpleado;
    }

    
    
    
    public void insertarEmpleado( JTextField paranomEmpleado, JTextField paraapelliEmpleado, JTextField paracedulaEmpleado, JTextField paracelularEmpleado, JTextField paracorreoEmpleado, JTextField paradireccionEmpleado
            ) {
   
        setNombreEmpleado(paranomEmpleado.getText());
        setApellidoEmpleado(paraapelliEmpleado.getText());
        setCedulaEmpleado(paracedulaEmpleado.getText());
          setCelularEmpleado(paracelularEmpleado.getText());
     
         setCorreoEmpleado(paracorreoEmpleado.getText());
           setDireccionEmpleado(paradireccionEmpleado.getText());
           
        CONEXION objetoConexion = new CONEXION();
        String consulta = "insert into Empleado(nombreEmpleado,apellidoEmpleado,cedulaEmpleado,celularEmpleado,correoEmpleado,direccionEmpleado)values(?,?,?,?,?,?);";
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
           
            cs.setString(1, getNombreEmpleado());
            cs.setString(2, getApellidoEmpleado());
            cs.setString(3, getCedulaEmpleado());
            cs.setString(4, getCelularEmpleado());
            cs.setString(5, getCorreoEmpleado());
            cs.setString(6, getDireccionEmpleado());
              
            cs.execute();

            JOptionPane.showMessageDialog(null, "Se insertó el nuevo empleado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se insertó el nuevo empleado: " + e.getMessage());
        }
    }



    public void MostrarEmpleado(JTable jEMPLEADOS) {
        CONEXION objetoConexion = new CONEXION();
        DefaultTableModel modelo = new DefaultTableModel();

        TableRowSorter<TableModel> OrdenarTabla = new TableRowSorter<>(modelo);
        jEMPLEADOS.setRowSorter(OrdenarTabla);

        modelo.addColumn("Id");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Cedula");
        modelo.addColumn("Celular");
        modelo.addColumn("Correo");
        modelo.addColumn("Direccion");
        
        jEMPLEADOS.setModel(modelo);

        String sql = "SELECT * FROM Empleado;";
        String[] datos = new String[7];

        try {
            java.sql.Statement ps = objetoConexion.estableceConexion().createStatement();
            ResultSet rs = ps.executeQuery(sql);

            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                modelo.addRow(datos);
            }

            jEMPLEADOS.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros" + e.toString());
        }
    }
    
    
    
    public void SeleccionarEmpleado(JTable paraTablaEmpleado,JTextField paraId, JTextField paranomEmpleado, JTextField paraapelliEmpleado, JTextField paracedulaEmpleado, JTextField paracelularEmpleado, JTextField paracorreoEmpleado, JTextField paradireccionEmpleado){
        try {
            int fila = paraTablaEmpleado.getSelectedRow();
            if(fila >= 0){
                paraId.setText(paraTablaEmpleado.getValueAt(fila, 0).toString());
                paranomEmpleado.setText(paraTablaEmpleado.getValueAt(fila, 1).toString());
                paraapelliEmpleado.setText(paraTablaEmpleado.getValueAt(fila, 2).toString());
                paracedulaEmpleado.setText(paraTablaEmpleado.getValueAt(fila, 3).toString());
                paracelularEmpleado.setText(paraTablaEmpleado.getValueAt(fila, 4).toString());
                paracorreoEmpleado.setText(paraTablaEmpleado.getValueAt(fila, 5).toString());
                paradireccionEmpleado.setText(paraTablaEmpleado.getValueAt(fila, 6).toString());
            } else {
                JOptionPane.showMessageDialog(null, "No se ha seleccionado una fila");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }
    
    public void ModificarEmpleado(JTextField paraId, JTextField paranomEmpleado, JTextField paraapelliEmpleado, JTextField paracedulaEmpleado, JTextField paracelularEmpleado, JTextField paracorreoEmpleado, JTextField paradireccionEmpleado) {
        int id_empleado = Integer.parseInt(paraId.getText());
        String NombreEmpleado = paranomEmpleado.getText();
        String ApellidoEmpleado = paraapelliEmpleado.getText();
        String CedulaEmpleado = paracedulaEmpleado.getText();
        int Celular_Empleado = Integer.parseInt(paracelularEmpleado.getText());
        String CorreoEmpleado = paracorreoEmpleado.getText();
        String DireccionEmpleado = paradireccionEmpleado.getText();
        
        CONEXION objetoConexion = new CONEXION();
        String consulta = "UPDATE Empleado SET nombreEmpleado=?, apellidoEmpleado=?, cedulaEmpleado=?, celularEmpleado=?, correoEmpleado=?, direccionEmpleado=? WHERE idEmpleado=?;";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setString(1, NombreEmpleado);
            cs.setString(2, ApellidoEmpleado);
            cs.setString(3, CedulaEmpleado);
            cs.setInt(4, Celular_Empleado);
            cs.setString(5, CorreoEmpleado);
            cs.setString(6, DireccionEmpleado);
            cs.setInt(7, id_empleado);
            cs.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Modificación exitosa");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
        }
    }
    
    public void EliminarEmpleado(JTextField paraId, JTextField paranomEmpleado, JTextField paraapelliEmpleado, JTextField paracedulaEmpleado, JTextField paracelularEmpleado, JTextField paracorreoEmpleado, JTextField paradireccionEmpleado) {
        int id_empleado = Integer.parseInt(paraId.getText());
        CONEXION objetoConexion = new CONEXION();
        String consulta = "DELETE FROM Empleado WHERE idEmpleado = ?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setInt(1, id_empleado);
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar: " + e.toString());
        }
    }

    
    
    
    
    
    
    
}

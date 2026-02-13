
package CLASES;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class CCLIENTES {
    private int idCliente;
     private String nombreCliente;
     private String apellidoCliente;
     private String cedulaCliente;
     private int celularCliente;
     private String correoCliente;
     private String direccionCliente;

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getApellidoCliente() {
        return apellidoCliente;
    }

    public void setApellidoCliente(String apellidoCliente) {
        this.apellidoCliente = apellidoCliente;
    }

    public String getCedulaCliente() {
        return cedulaCliente;
    }

    public void setCedulaCliente(String cedulaCliente) {
        this.cedulaCliente = cedulaCliente;
    }

    public int getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(int celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }
        



    // Otros métodos

    public void insertarCliente( JTextField paraNombre, JTextField paraApellido,
                                JTextField paraCedula, JTextField paraCelular,
                                JTextField paraCorreo, JTextField paraDireccion) {
     
      
        setNombreCliente(paraNombre.getText());
        setApellidoCliente(paraApellido.getText());
        setCedulaCliente(paraCedula.getText());
        setCelularCliente(Integer.parseInt(paraCelular.getText()));
        setCorreoCliente(paraCorreo.getText());
        setDireccionCliente(paraDireccion.getText());

        CONEXION objetoConexion = new CONEXION();
        String consulta = "INSERT INTO Cliente (nombreCliente, apellidoCliente, cedulaCliente, celularCliente, correoCliente, direccionCliente) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
               
            cs.setString(1, getNombreCliente());
            cs.setString(2, getApellidoCliente());
            cs.setString(3, getCedulaCliente());
            cs.setInt(4, getCelularCliente());
            cs.setString(5, getCorreoCliente());
            cs.setString(6, getDireccionCliente());

            cs.execute();

            JOptionPane.showMessageDialog(null, "Se insertó el nuevo CLIENTE");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se insertó el nuevo CLIENTE: " + e.getMessage());
        }
    }

    public void mostrarCliente(JTable jCLIENTE) {
        CONEXION objetoConexion = new CONEXION();
        DefaultTableModel modelo = new DefaultTableModel();

        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<>(modelo);
        jCLIENTE.setRowSorter(ordenarTabla);

        modelo.addColumn("Id");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Cedula");
        modelo.addColumn("Celular");
        modelo.addColumn("Correo");
        modelo.addColumn("Direccion");

        jCLIENTE.setModel(modelo);

        String sql = "SELECT * FROM Cliente";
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

            jCLIENTE.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros" + e.toString());
        }
    }

    public void seleccionarCliente(JTable jCLIENTE, JTextField paraId,JTextField paraNombre, JTextField paraApellido,
                                JTextField paraCedula, JTextField paraCelular,
                                JTextField paraCorreo, JTextField paraDireccion) {
        try {
            int fila = jCLIENTE.getSelectedRow();
            if (fila >= 0) {
                paraId.setText(jCLIENTE.getValueAt(fila, 0).toString());
                paraNombre.setText(jCLIENTE.getValueAt(fila, 1).toString());
                paraApellido.setText(jCLIENTE.getValueAt(fila, 2).toString());
                paraCedula.setText(jCLIENTE.getValueAt(fila, 3).toString());
                paraCelular.setText(jCLIENTE.getValueAt(fila, 4).toString());
                paraCorreo.setText(jCLIENTE.getValueAt(fila, 5).toString());
                paraDireccion.setText(jCLIENTE.getValueAt(fila, 6).toString());
            } else {
                JOptionPane.showMessageDialog(null, "No se ha seleccionado una fila");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }

    public void modificarCliente( JTextField paraId,JTextField paraNombre, JTextField paraApellido,
                                JTextField paraCedula, JTextField paraCelular,
                                JTextField paraCorreo, JTextField paraDireccion) {
        int idCliente = Integer.parseInt(paraId.getText());
        String nombreCliente = paraNombre.getText();
        String apellidoCliente = paraApellido.getText();
        String cedulaCliente = paraCedula.getText();
        int celularCliente = Integer.parseInt(paraCelular.getText());
        String correoCliente = paraCorreo.getText();
        String direccionCliente = paraDireccion.getText();

        CONEXION objetoConexion = new CONEXION();
        String consulta = "UPDATE Cliente SET nombreCliente=?, apellidoCliente=?, cedulaCliente=?, celularCliente=?, correoCliente=?, direccionCliente=? WHERE idCliente=?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setString(1, nombreCliente);
            cs.setString(2, apellidoCliente);
            cs.setString(3, cedulaCliente);
            cs.setInt(4, celularCliente);
            cs.setString(5, correoCliente);
            cs.setString(6, direccionCliente);
            cs.setInt(7, idCliente);
            
            cs.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Modificación exitosa");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
        }
    }

    public void eliminarCliente(JTextField paraId) {
        int idCliente = Integer.parseInt(paraId.getText());
        CONEXION objetoConexion = new CONEXION();
        String consulta = "DELETE FROM Cliente WHERE idCliente = ?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setInt(1, idCliente);
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar: " + e.toString());
        }
    }

}

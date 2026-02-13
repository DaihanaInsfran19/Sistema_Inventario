
package CLASES;

import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import java.sql.CallableStatement;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.sql.ResultSet;

public class CPROVEEDOR {
    private int idProeveedor ;
 private String nombreProeveedor ;
private String apellidoProeveedor ;
private String cedulaProeveedor ;
private int celularProeveedor ;
private String correoProeveedor ;
private String empresaProeveedor ;
private String direccionProeveedor;

    public int getIdProeveedor() {
        return idProeveedor;
    }

    public void setIdProeveedor(int idProeveedor) {
        this.idProeveedor = idProeveedor;
    }

    public String getNombreProeveedor() {
        return nombreProeveedor;
    }

    public void setNombreProeveedor(String nombreProeveedor) {
        this.nombreProeveedor = nombreProeveedor;
    }

    public String getApellidoProeveedor() {
        return apellidoProeveedor;
    }

    public void setApellidoProeveedor(String apellidoProeveedor) {
        this.apellidoProeveedor = apellidoProeveedor;
    }

    public String getCedulaProeveedor() {
        return cedulaProeveedor;
    }

    public void setCedulaProeveedor(String cedulaProeveedor) {
        this.cedulaProeveedor = cedulaProeveedor;
    }

    public int getCelularProeveedor() {
        return celularProeveedor;
    }

    public void setCelularProeveedor(int celularProeveedor) {
        this.celularProeveedor = celularProeveedor;
    }

    public String getCorreoProeveedor() {
        return correoProeveedor;
    }

    public void setCorreoProeveedor(String correoProeveedor) {
        this.correoProeveedor = correoProeveedor;
    }

    public String getEmpresaProeveedor() {
        return empresaProeveedor;
    }

    public void setEmpresaProeveedor(String empresaProeveedor) {
        this.empresaProeveedor = empresaProeveedor;
    }

    public String getDireccionProeveedor() {
        return direccionProeveedor;
    }

    public void setDireccionProeveedor(String direccionProeveedor) {
        this.direccionProeveedor = direccionProeveedor;
    }


    public void insertarProveedor(JTextField paraidProeevedror, JTextField paranomProeevedror, JTextField paraapelliProeevedror,
                                JTextField paracedulaProeevedror, JTextField paracelularProeevedror,
                                JTextField paracorreoProeevedror,JTextField paraempresaProeevedror, JTextField paradireccionProeevedror) {
   
      
        setNombreProeveedor(paranomProeevedror.getText());
        setApellidoProeveedor(paraapelliProeevedror.getText());
        setCedulaProeveedor(paracedulaProeevedror.getText());
        setCelularProeveedor(Integer.parseInt(paracelularProeevedror.getText()));
        setCorreoProeveedor(paracorreoProeevedror.getText());
         setEmpresaProeveedor(paraempresaProeevedror.getText());
        setDireccionProeveedor(paradireccionProeevedror.getText());

        CONEXION objetoConexion = new CONEXION();
        String consulta = "insert into Proeveedor(nombreProeveedor,apellidoProeveedor,cedulaProeveedor,celularProeveedor,correoProeveedor,empresaProeveedor,direccionProeveedor)values(?,?,?,?,?,?,?);";
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
               
            cs.setString(1, getNombreProeveedor());
            cs.setString(2, getApellidoProeveedor());
            cs.setString(3, getCedulaProeveedor());
            cs.setInt(4, getCelularProeveedor());
            cs.setString(5, getCorreoProeveedor());
            cs.setString(6, getEmpresaProeveedor());
              cs.setString(7, getDireccionProeveedor());
            
            cs.execute();

            JOptionPane.showMessageDialog(null, "Se insertó el nuevo Proveedores:");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se insertó el nuevo Proveedores: " + e.getMessage());
        }
       
    }
    
    
    public void mostrarProveedor(JTable paraTablaProveedores) {
        CONEXION objetoConexion = new CONEXION();
        DefaultTableModel modelo = new DefaultTableModel();

        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<>(modelo);
        paraTablaProveedores.setRowSorter(ordenarTabla);

        modelo.addColumn("Id");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Cedula");
        modelo.addColumn("Celular");
        modelo.addColumn("Correo");
          modelo.addColumn("Empresa");
        modelo.addColumn("Direccion");

        paraTablaProveedores.setModel(modelo);

        String sql = "SELECT * FROM Proeveedor";
        String[] datos = new String[8];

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
                 datos[7] = rs.getString(8);
                modelo.addRow(datos);
            }

            paraTablaProveedores.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros" + e.toString());
        }
    }
    
    
     public void seleccionarProveedor(JTable paraTablaProveedores,JTextField paraidProeevedror, JTextField paranomProeevedror, JTextField paraapelliProeevedror,
                                JTextField paracedulaProeevedror, JTextField paracelularProeevedror,
                                JTextField paracorreoProeevedror,JTextField paraempresaProeevedror, JTextField paradireccionProeevedror) {
        try {
            int fila = paraTablaProveedores.getSelectedRow();
            if (fila >= 0) {
                paraidProeevedror.setText(paraTablaProveedores.getValueAt(fila, 0).toString());
                paranomProeevedror.setText(paraTablaProveedores.getValueAt(fila, 1).toString());
                paraapelliProeevedror.setText(paraTablaProveedores.getValueAt(fila, 2).toString());
                paracedulaProeevedror.setText(paraTablaProveedores.getValueAt(fila, 3).toString());
                paracelularProeevedror.setText(paraTablaProveedores.getValueAt(fila, 4).toString());
                paracorreoProeevedror.setText(paraTablaProveedores.getValueAt(fila, 5).toString());
                paraempresaProeevedror.setText(paraTablaProveedores.getValueAt(fila, 6).toString());
                 paradireccionProeevedror.setText(paraTablaProveedores.getValueAt(fila, 7).toString());
            } else {
                JOptionPane.showMessageDialog(null, "No se ha seleccionado una fila");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }
    
    public void modificarProveedor(JTextField paraidProeevedror, JTextField paranomProeevedror, JTextField paraapelliProeevedror,
                                JTextField paracedulaProeevedror, JTextField paracelularProeevedror,
                                JTextField paracorreoProeevedror,JTextField paraempresaProeevedror, JTextField paradireccionProeevedror) {
        int idProeveedor = Integer.parseInt(paraidProeevedror.getText());
        String nombreProeveedor = paranomProeevedror.getText();
        String apellidoProeveedor = paraapelliProeevedror.getText();
        String cedulaProeveedor = paracedulaProeevedror.getText();
        int celularProeveedor = Integer.parseInt(paracelularProeevedror.getText());
        String correoProeveedor = paracorreoProeevedror.getText();
          String empresaProeveedor = paraempresaProeevedror.getText();
        String direccionProeveedor = paradireccionProeevedror.getText();

        CONEXION objetoConexion = new CONEXION();
        String consulta = "UPDATE Proeveedor SET nombreProeveedor=?,apellidoProeveedor=?,cedulaProeveedor=?,celularProeveedor=?,correoProeveedor=?,empresaProeveedor=?,direccionProeveedor=? where Proeveedor.idProeveedor=?;";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setString(1, nombreProeveedor);
            cs.setString(2, apellidoProeveedor);
            cs.setString(3, cedulaProeveedor);
            cs.setInt(4, celularProeveedor);
            cs.setString(5, correoProeveedor);
             cs.setString(6, empresaProeveedor);
            cs.setString(7, direccionProeveedor);
            cs.setInt(8, idProeveedor);
            
            cs.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Modificación exitosa");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
        }
    }
    
    public void eliminarProveedor(JTextField paraidProeevedror) {
        int idCliente = Integer.parseInt(paraidProeevedror.getText());
        CONEXION objetoConexion = new CONEXION();
        String consulta = "delete from Proeveedor where  Proeveedor.idProeveedor=?;";
        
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



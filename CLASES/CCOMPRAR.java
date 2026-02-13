
package CLASES;

import javax.swing.table.DefaultTableModel;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.sql.ResultSet;

public class CCOMPRAR {

    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getNombre_cliente() {
        return Nombre_cliente;
    }

    public void setNombre_cliente(String Nombre_cliente) {
        this.Nombre_cliente = Nombre_cliente;
    }

    public String getTipo_pago() {
        return tipo_pago;
    }

    public void setTipo_pago(String tipo_pago) {
        this.tipo_pago = tipo_pago;
    }

    public String getPrecio_Compra() {
        return precio_Compra;
    }

    public void setPrecio_Compra(String precio_Compra) {
        this.precio_Compra = precio_Compra;
    }

    public String getId_Producto() {
        return id_Producto;
    }

    public void setId_Producto(String id_Producto) {
        this.id_Producto = id_Producto;
    }

    public String getMarca_Compra() {
        return marca_Compra;
    }

    public void setMarca_Compra(String marca_Compra) {
        this.marca_Compra = marca_Compra;
    }

    public String getModelo_Compra() {
        return modelo_Compra;
    }

    public void setModelo_Compra(String modelo_Compra) {
        this.modelo_Compra = modelo_Compra;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(String id_empleado) {
        this.id_empleado = id_empleado;
    }
    private int idCompra ;
    private String fechaCompra;
    private String Nombre_cliente;
    private String tipo_pago;
    private String precio_Compra;
    private String id_Producto;
    private String marca_Compra; 
    private String modelo_Compra;
    private String descripcion;
    private String id_empleado;
         
         
    
     public void insertarCompra(JTextField IDCOMPRA, JTextField FECHA_COMPRA,JTextField NOM_CLIENTE,JTextField TIPO_PAGO,
             JTextField PRECIO_COMPRA,JTextField ID_PRODUC,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,JTextField ID_EMPLEA
      ) {
    setFechaCompra(FECHA_COMPRA.getText());
    setNombre_cliente(NOM_CLIENTE.getText());
    setTipo_pago(TIPO_PAGO.getText());
    setPrecio_Compra(PRECIO_COMPRA.getText());
    setId_Producto(ID_PRODUC.getText());
    setMarca_Compra(MARCA.getText());
    setModelo_Compra(MODELO.getText());
    setDescripcion(DESCRIPCION.getText());
    setId_empleado(ID_EMPLEA.getText());
   
    CONEXION objetoConexion = new CONEXION();
    try {
        String consultaCompra = "insert into Compra(fechaCompra,Nombre_cliente,tipo_Pago,precio_Compra,id_Producto,marca_Compra,modelo_Compra,descripcion,id_empleadovalues(?,?,?,?,?,?,?,?,?);";
        PreparedStatement psCompra= objetoConexion.estableceConexion().prepareStatement(consultaCompra);
       
       
       psCompra.setString(1, getFechaCompra());
        psCompra.setString(2, getNombre_cliente());
       psCompra.setString(3,getTipo_pago ());
        psCompra.setString(4,getPrecio_Compra ());
        psCompra.setString(5,getId_Producto ());
        psCompra.setString(6,getMarca_Compra());
        psCompra.setString(7,getModelo_Compra());
        psCompra.setString(8,getDescripcion());
        psCompra.setString(9,getId_empleado());
        psCompra.execute();
       
       psCompra.execute();

        JOptionPane.showMessageDialog(null, "Se insertó la nueva datos .");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "No se insertó: " + e.getMessage());
    }
    
    
    
}
   
    public void mostrarCompra(JTable paraTablaCompra) {
        CONEXION objetoConexion = new CONEXION();
        DefaultTableModel modelo = new DefaultTableModel();

        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<>(modelo);
        paraTablaCompra.setRowSorter(ordenarTabla);
            modelo.addColumn("Id");
            modelo.addColumn("NOMBRE DE CLIENTE");
            modelo.addColumn("TIPO DE PAGO");
            modelo.addColumn("PRECIO");
            modelo.addColumn("ID PRODUCTO");
            modelo.addColumn("MARCA");
            modelo.addColumn("MODELO");
            modelo.addColumn("DESCRIPCION");
            modelo.addColumn("ID EMPLEADO");

        paraTablaCompra.setModel(modelo);

        String sql = "SELECT * FROM Compra;";
        String[] datos = new String[3]; 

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
                datos[8] = rs.getString(9);
               
                modelo.addRow(datos);
            }

            paraTablaCompra.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros: " + e.toString());
        }
    }
    
    
    public void seleccionarCompra(JTable paraTablaCompra,JTextField FECHA_COMPRA,JTextField NOM_CLIENTE,JTextField TIPO_PAGO,
             JTextField PRECIO_COMPRA,JTextField ID_PRODUC,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,
             JTextField ID_EMPLEA
       ) {
        try {
            int fila = paraTablaCompra.getSelectedRow();
            if (fila >= 0) {
                FECHA_COMPRA.setText(paraTablaCompra.getValueAt(fila, 1).toString());
                NOM_CLIENTE.setText(paraTablaCompra.getValueAt(fila, 2).toString());
                TIPO_PAGO.setText(paraTablaCompra.getValueAt(fila, 3).toString());
                PRECIO_COMPRA.setText(paraTablaCompra.getValueAt(fila, 4).toString());
                ID_PRODUC.setText(paraTablaCompra.getValueAt(fila, 5).toString());
                MARCA.setText(paraTablaCompra.getValueAt(fila, 6).toString());
                MODELO.setText(paraTablaCompra.getValueAt(fila, 7).toString());
                DESCRIPCION.setText(paraTablaCompra.getValueAt(fila, 8).toString());   
                ID_EMPLEA.setText(paraTablaCompra.getValueAt(fila, 9).toString()); 
                
            } else {
                JOptionPane.showMessageDialog(null, "No se ha seleccionado una fila");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }
    
    
     public void modificarCompra(JTable paraTablaCompra,JTextField IDCOMPRA,JTextField FECHA_COMPRA,JTextField NOM_CLIENTE,JTextField TIPO_PAGO,
             JTextField PRECIO_COMPRA,JTextField ID_PRODUC,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,JTextField ID_EMPLEA
       ) {
       
         
        int idCompra = Integer.parseInt(IDCOMPRA.getText());
          String fechaCompra = FECHA_COMPRA.getText();
        String Nombre_cliente = NOM_CLIENTE.getText();
        String tipo_pago = TIPO_PAGO.getText();
        String precio_Compra = PRECIO_COMPRA.getText();
        String id_Producto = ID_PRODUC.getText();
        String marca_Compra = MARCA.getText();
        String modelo_Compra = MODELO.getText();
        String descripcion = DESCRIPCION.getText();
        String id_empleado = ID_EMPLEA.getText();
    
     
         
        CONEXION objetoConexion = new CONEXION();
        String consulta = "UPDATE Compra SET fechaCompra=?,Nombre_cliente=?,tipo_Pago=?,precio_Compra=?,id_Producto=?,marca_Compra=?,modelo_Compra=?,descripcion=?,id_empleado=? WHERE idCompra=?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);

              cs.setString(1, fechaCompra);
              cs.setString(2, Nombre_cliente);
              cs.setString(3, tipo_pago);
              cs.setString(4, precio_Compra);
              cs.setString(5, id_Producto);
              cs.setString(6, marca_Compra);
              cs.setString(7, modelo_Compra);
              cs.setString(8, descripcion);
              cs.setString(9, id_empleado);
              cs.setInt(10, idCompra);
              cs.executeUpdate();

            JOptionPane.showMessageDialog(null, "Modificación exitosa");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
        }
    }
    
    
     public void eliminarCompra(JTable paraTablaCompra,JTextField IDCOMPRA,JTextField FECHA_COMPRA,JTextField NOM_CLIENTE,JTextField TIPO_PAGO,
             JTextField PRECIO_COMPRA,JTextField ID_PRODUC,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,JTextField ID_EMPLEA) {
        int idCompra = Integer.parseInt(IDCOMPRA.getText());
        CONEXION objetoConexion = new CONEXION();
        String consulta = "DELETE FROM Compra WHERE idCompra=?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setInt(1, idCompra);
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar: " + e.toString());
        }
    }
   
    
}
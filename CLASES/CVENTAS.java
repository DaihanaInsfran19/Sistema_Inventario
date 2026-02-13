
package CLASES;

import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.sql.ResultSet;
import javax.swing.JTextField;
import java.sql.CallableStatement;
import javax.swing.JOptionPane;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class CVENTAS extends  CONEXION  {

    public int getIdVentas() {
        return idVentas;
    }

    public void setIdVentas(int idVentas) {
        this.idVentas = idVentas;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;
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

    public String getPrecio_venta() {
        return precio_venta;
    }

    public void setPrecio_venta(String precio_venta) {
        this.precio_venta = precio_venta;
    }

    public String getId_Producto() {
        return id_Producto;
    }

    public void setId_Producto(String id_Producto) {
        this.id_Producto = id_Producto;
    }

    public String getMarca_venta() {
        return marca_venta;
    }

    public void setMarca_venta(String marca_venta) {
        this.marca_venta = marca_venta;
    }

    public String getModelo_venta() {
        return modelo_venta;
    }

    public void setModelo_venta(String modelo_venta) {
        this.modelo_venta = modelo_venta;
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
    private int idVentas;
    private String fechaVenta;
    private String Nombre_cliente;
    private String tipo_pago;
    private String precio_venta;
    private String id_Producto;
    private String marca_venta; 
    private String modelo_venta;
    private String descripcion;
    private String id_empleado;
  

    public void insertarVentas(JTextField IDVENTA, JTextField FECHA, JTextField NOMCLIENTE, JTextField TIPOPAGO,
       JTextField PRECIO,JTextField IDPRODUCTO,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,JTextField IDEMPLEADO  
      ) {
    setFechaVenta(FECHA.getText());
    setNombre_cliente(NOMCLIENTE.getText());
    setTipo_pago(TIPOPAGO.getText());
    setPrecio_venta(PRECIO.getText());
    setId_Producto(IDPRODUCTO.getText());
    setMarca_venta(MARCA.getText());
    setModelo_venta(MODELO.getText());
    setDescripcion(DESCRIPCION.getText());
    setId_empleado(IDEMPLEADO.getText());
   
   
    CONEXION objetoConexion = new CONEXION();
    try {
        String consultaVenta = "INSERT INTO Ventas (fechaVenta,Nombre_cliente,tipo_pago,precio_venta,id_Producto,marca_venta,modelo_venta,descripcion,id_empleado) VALUES (?,?,?,?,?,?,?,?,?)";
        PreparedStatement psVenta = objetoConexion.estableceConexion().prepareStatement(consultaVenta);
        psVenta.setString(1, getFechaVenta());
        psVenta.setString(2, getNombre_cliente());
       psVenta.setString(3,getTipo_pago ());
        psVenta.setString(4,getPrecio_venta ());
        psVenta.setString(5,getId_Producto ());
        psVenta.setString(6,getMarca_venta());
        psVenta.setString(7,getModelo_venta());
        psVenta.setString(8,getDescripcion());
        psVenta.setString(9,getId_empleado());
        psVenta.execute();

        JOptionPane.showMessageDialog(null, "Se insertó la nueva venta .");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "No se insertó la nueva venta ni el nuevo venta: " + e.getMessage());
    }
}

    public void mostrarVentas(JTable paraTablaVentas) {
        CONEXION objetoConexion = new CONEXION();
        DefaultTableModel modelo = new DefaultTableModel();

        TableRowSorter<TableModel> ordenarTabla = new TableRowSorter<>(modelo);
        paraTablaVentas.setRowSorter(ordenarTabla);
            modelo.addColumn("Id");
            modelo.addColumn("NOMBRE DE CLIENTE");
            modelo.addColumn("TIPO DE PAGO");
            modelo.addColumn("PRECIO");
            modelo.addColumn("ID PRODUCTO");
            modelo.addColumn("MARCA");
            modelo.addColumn("MODELO");
            modelo.addColumn("DESCRIPCION");
            modelo.addColumn("ID EMPLEADO");
   
          

        paraTablaVentas.setModel(modelo);

        String sql = "SELECT * FROM Ventas;";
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

            paraTablaVentas.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros: " + e.toString());
        }
    }

    public void seleccionarVentas(JTable paraTablaVentas,JTextField IDVENTA, JTextField FECHA, JTextField NOMCLIENTE, JTextField TIPOPAGO,
       JTextField PRECIO,JTextField IDPRODUCTO,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,JTextField IDEMPLEADO 
       ) {
        try {
            int fila = paraTablaVentas.getSelectedRow();
            if (fila >= 0) {
                IDVENTA.setText(paraTablaVentas.getValueAt(fila, 0).toString());
                FECHA.setText(paraTablaVentas.getValueAt(fila, 1).toString());
                NOMCLIENTE.setText(paraTablaVentas.getValueAt(fila, 2).toString());
                TIPOPAGO.setText(paraTablaVentas.getValueAt(fila, 3).toString());
                PRECIO.setText(paraTablaVentas.getValueAt(fila, 4).toString());
                IDPRODUCTO.setText(paraTablaVentas.getValueAt(fila, 5).toString());
                MARCA.setText(paraTablaVentas.getValueAt(fila, 6).toString());
                MODELO.setText(paraTablaVentas.getValueAt(fila, 7).toString());
                DESCRIPCION.setText(paraTablaVentas.getValueAt(fila, 8).toString());   
                IDEMPLEADO.setText(paraTablaVentas.getValueAt(fila, 9).toString());  
                
            } else {
                JOptionPane.showMessageDialog(null, "No se ha seleccionado una fila");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }

    public void modificarVentas(JTable paraTablaVentas,JTextField IDVENTA, JTextField FECHA, JTextField NOMCLIENTE, JTextField TIPOPAGO,
       JTextField PRECIO,JTextField IDPRODUCTO,JTextField MARCA,JTextField MODELO,JTextField DESCRIPCION,JTextField IDEMPLEADO
       ) {
        int idVentas = Integer.parseInt(IDVENTA.getText());
          String fechaVenta = FECHA.getText();
        String Nombre_cliente = NOMCLIENTE.getText();
        String tipo_pago = TIPOPAGO.getText();
        String precio_venta = PRECIO.getText();
        String id_Producto = IDPRODUCTO.getText();
        String marca_venta = MARCA.getText();
        String modelo_venta = MODELO.getText();
        String descripcion = DESCRIPCION.getText();
        String id_empleado = IDEMPLEADO.getText();
        
   

        CONEXION objetoConexion = new CONEXION();
        String consulta = "UPDATE Ventas SET fechaVenta=?,Nombre_cliente=?,tipo_pago=?,precio_venta=?,id_Producto=?,marca_venta=?,modelo_venta=?,descripcion=?,id_empleado=? WHERE idVentas=?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
           cs.setString(1, fechaVenta);
        cs.setString(2, Nombre_cliente);
        cs.setString(3, tipo_pago);
        cs.setString(4, precio_venta);
        cs.setString(5, id_Producto);
        cs.setString(6, marca_venta);
        cs.setString(7, modelo_venta);
        cs.setString(8, descripcion);
        cs.setString(9, id_empleado);
        cs.setInt(10, idVentas);
        cs.executeUpdate();
            
            cs.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Modificación exitosa");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
        }
    }

    public void eliminarVentas(JTextField paraidventas) {
        int idVentas  = Integer.parseInt(paraidventas.getText());
        CONEXION objetoConexion = new CONEXION();
        String consulta = "DELETE FROM Ventas WHERE idVentas=?";
        
        try {
            CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
            cs.setInt(1, idVentas);
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar: " + e.toString());
        }
    }
    
    
    
}



package CLASES;


import java.sql.ResultSet;
import javax.swing.JTextField;
import java.sql.CallableStatement;
import javax.swing.JOptionPane;
import java.sql.SQLException;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class PRODUCTO {

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getFehca() {
        return Fehca;
    }

    public void setFehca(String Fehca) {
        this.Fehca = Fehca;
    }

    public String getLote() {
        return Lote;
    }

    public void setLote(String Lote) {
        this.Lote = Lote;
    }

    public String getTipocompra() {
        return Tipocompra;
    }

    public void setTipocompra(String Tipocompra) {
        this.Tipocompra = Tipocompra;
    }

    public String getPrecio() {
        return Precio;
    }

    public void setPrecio(String Precio) {
        this.Precio = Precio;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    }

    public String getDisponibilidad() {
        return Disponibilidad;
    }

    public void setDisponibilidad(String Disponibilidad) {
        this.Disponibilidad = Disponibilidad;
    }

    
       
private int idProducto;
    private String Fehca;
    private String Lote;
    private String Tipocompra;
        private String Precio;
            private String Marca ;
             private String Modelo;
            private String Descripcion ;

      private String Categoria;
            private String Disponibilidad;



  



public void insertarProducto(JTextField paraId, JTextField paraFecha, JTextField paraLote, JTextField paraTipoCom,
                             JTextField paraPrecio, JTextField paraMarca, JTextField paraModelo, JTextField paraDescrip,
                             JTextField Categoria, JTextField Disponibilidad) {
    setFehca(paraFecha.getText());
    setLote(paraLote.getText());
    setTipocompra(paraTipoCom.getText());
    setPrecio(paraPrecio.getText());
    setMarca(paraMarca.getText());
    setModelo(paraModelo.getText());
    setDescripcion(paraDescrip.getText());
      setCategoria(Categoria.getText());
    setDisponibilidad(Disponibilidad.getText());
    
    CONEXION objetoConexion = new CONEXION();
    String consulta = "insert into Productos(fecha_ingreso_Productos,Lote_ingreso,tipoProductos,precio,marcaAuto,modelo,descripcion,categoria,disponibilidad) values (?, ?, ?, ?, ?, ?, ?,?,?)";
    try {
        CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);

        cs.setString(1, getFehca());
        cs.setString(2, getLote());
        cs.setString(3, getTipocompra());
        cs.setString(4, getPrecio());
        cs.setString(5, getMarca());
        cs.setString(6, getModelo());
        cs.setString(7, getDescripcion());
        cs.setString(8,getCategoria()); // Establecer la categoría en la consulta
           cs.setString(9,getDisponibilidad()); 
        cs.execute();

        JOptionPane.showMessageDialog(null, "Se insertó el nuevo producto");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "No se insertó el nuevo producto: " + e.getMessage());
    }
}


 public void MostrarProducto(JTable paraTablaProducto) {
    CONEXION objetoConexion = new CONEXION();
    DefaultTableModel modelo = new DefaultTableModel();

    // Se establece un TableRowSorter para ordenar la tabla
    TableRowSorter<TableModel> OrdenarTabla = new TableRowSorter<>(modelo);
    paraTablaProducto.setRowSorter(OrdenarTabla);

    // Se agregan las columnas al modelo de la tabla
    modelo.addColumn("ID");
    modelo.addColumn("FECHA");
    modelo.addColumn("LOTE");
    modelo.addColumn("TIPO DE COMPRA");
    modelo.addColumn("PRECIO");
    modelo.addColumn("MARCA");
    modelo.addColumn("MODELO");
    modelo.addColumn("DESCRIPCION");
    modelo.addColumn("CATEGORIA");
    modelo.addColumn("DISPONIBILIDAD");

    try {
        java.sql.Statement ps = objetoConexion.estableceConexion().createStatement();
        ResultSet rs = ps.executeQuery("SELECT * FROM Productos");

        // Se recorre el ResultSet y se agregan las filas al modelo de la tabla
        while (rs.next()) {
            Object[] fila = new Object[10];
            for (int i = 0; i < 10; i++) {
                fila[i] = rs.getString(i + 1);
            }
            modelo.addRow(fila);
        }

        paraTablaProducto.setModel(modelo); // Se establece el modelo en la tabla
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "No se pudieron mostrar los registros: " + e.toString());
    }
}

    public void SeleccionarProducto(JTable paraTablaProducto,JTextField paraId, JTextField paraFecha, JTextField paraLote, JTextField paraTipoCom,
                             JTextField paraPrecio, JTextField paraMarca, JTextField paraModelo, JTextField paraDescrip,
                             JTextField Categoria, JTextField Disponibilidad) {
    try {
        int fila = paraTablaProducto.getSelectedRow();
        if (fila >= 0) {
            paraId.setText(paraTablaProducto.getValueAt(fila, 0).toString());
            paraFecha.setText(paraTablaProducto.getValueAt(fila, 1).toString());
            paraLote.setText(paraTablaProducto.getValueAt(fila, 2).toString());
            paraTipoCom.setText(paraTablaProducto.getValueAt(fila, 3).toString());
            paraPrecio.setText(paraTablaProducto.getValueAt(fila, 4).toString());
            paraMarca.setText(paraTablaProducto.getValueAt(fila, 5).toString());
            paraModelo.setText(paraTablaProducto.getValueAt(fila, 6).toString());
            paraDescrip.setText(paraTablaProducto.getValueAt(fila, 7).toString());
            Categoria.setText(paraTablaProducto.getValueAt(fila, 8).toString());
            Disponibilidad.setText(paraTablaProducto.getValueAt(fila, 9).toString());
            
        } else {
            JOptionPane.showMessageDialog(null, "No se ha seleccionado una fila");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
    }
}

public void ModificarProducto(JTextField paraId, JTextField paraFecha, JTextField paraLote, JTextField paraTipoCom,
                             JTextField paraPrecio, JTextField paraMarca, JTextField paraModelo, JTextField paraDescrip,
                             JTextField paraCategoria, JTextField paraDisponibilidad) {
    int idProducto = Integer.parseInt(paraId.getText());
    String Fecha = paraFecha.getText();
    String Lote = paraLote.getText();
    String TipoCompra = paraTipoCom.getText();
    String Precio = paraPrecio.getText();
    String Marca = paraMarca.getText();
    String Modelo = paraModelo.getText();
    String Descripcion = paraDescrip.getText();
    String CategoriaSeleccionada = paraCategoria.getText();
    String DisponibilidadSeleccionada = paraDisponibilidad.getText();
        

    CONEXION objetoConexion = new CONEXION();
    String consulta = "UPDATE Productos SET fecha_ingreso_Productos=?, Lote_ingreso=?, tipoProductos=?, precio=?, marcaAuto=?, modelo=?, descripcion=?, categoria=?, disponibilidad=? WHERE idProductos=?";

    try {
        CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
        cs.setString(1, Fecha);
        cs.setString(2, Lote);
        cs.setString(3, TipoCompra);
        cs.setString(4, Precio);
        cs.setString(5, Marca);
        cs.setString(6, Modelo);
        cs.setString(7, Descripcion);
        cs.setString(8, CategoriaSeleccionada);
        cs.setString(9, DisponibilidadSeleccionada);
        cs.setInt(10, idProducto);
        cs.executeUpdate();

        JOptionPane.showMessageDialog(null, "Modificación exitosa");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al modificar: " + e.toString());
    }
}
    
   public void EliminarProducto(JTextField paraId, JTextField paraFecha, JTextField paraLote, JTextField paraTipoCom,
                             JTextField paraPrecio, JTextField paraMarca, JTextField paraModelo, JTextField paraDescrip,
                             JTextField Categoria, JTextField Disponibilidad) {
    int idProducto = Integer.parseInt(paraId.getText());
    CONEXION objetoConexion = new CONEXION();
    String consulta = "DELETE FROM Productos WHERE idProductos = ?";

    try {
        CallableStatement cs = objetoConexion.estableceConexion().prepareCall(consulta);
        cs.setInt(1, idProducto);
        cs.executeUpdate(); // Usar executeUpdate en lugar de execute para instrucciones de modificación

        JOptionPane.showMessageDialog(null, "Se eliminó correctamente");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "No se puede eliminar: " + e.toString());
    }
}

  
}

  


package CLASES;


import LOGIN.PRINCIPAL_MENU;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;




public class SISTEMAINVENTARIO extends JFrame {

    public void validaUsuario(JTextField NOM_USUARIO, JPasswordField CONTRASEÑA) {

        try {
            ResultSet rs = null;
            PreparedStatement ps = null;

            CLASES.CONEXION objetoConexion = new CLASES.CONEXION();

            String consulta = "select * from Usuarios where Usuarios.ingresoUsuario =(?) and Usuarios.ingresocontraseña=(?);";
            ps = objetoConexion.estableceConexion().prepareStatement(consulta);

            String contra = String.valueOf(CONTRASEÑA.getPassword());

            ps.setString(1, NOM_USUARIO.getText());
            ps.setString(2, contra);

            rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(null, "El Usuario es Correcto");
            PRINCIPAL_MENU objetoMenu = new PRINCIPAL_MENU();
                objetoMenu.setVisible(true);
                dispose();  // Cierra el JFrame actual (login)

            } else {
                JOptionPane.showMessageDialog(null, "El Usuario es INCORRECTO O LA CONTRASEÑA , VUELVA A INTENTAR");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR: " + e.toString());
        }
    }

}



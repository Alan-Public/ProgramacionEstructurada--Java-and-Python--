import javax.swing.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        /*
        Implementa un sistema de inicio de sesión con un máximo de 3 intentos.
        Usuario: admin, Contraseña: 1234.  
         */

        // Declaracion de variables
        String user = "", password = "";
        int i = 1;

        // Validacion de los datos de entrada
        do {
            user = JOptionPane.showInputDialog("Enter your user");
            if (!(user.equals("admin"))){
                JOptionPane.showMessageDialog(null, "Invalid user");
                i++;
                continue;
            }
            password = JOptionPane.showInputDialog("Enter your password");
            if (!(password.equals("1234"))){
                JOptionPane.showMessageDialog(null, "Invalid password");
                i++;
                continue;
            }else{
                // Impresion de resultado
                JOptionPane.showMessageDialog(null, "Succesfully Login");
                break;
            }
            
        } while (i<=3);
    }
}

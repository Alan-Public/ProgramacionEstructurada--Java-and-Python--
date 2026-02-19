import javax.swing.JOptionPane;

public class ejer2 {
    public static void main(String[] args) {
        int n = 0;
        boolean sentinel1 = true;
        String salida = "";

        do {
            try {
                do {
                    n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero"));
                } while (n <= 0 );

                sentinel1 = false;
                
            } catch (NumberFormatException error) {
                JOptionPane.showMessageDialog(null, "Ingresa un numero valido");
            }
        } while (sentinel1);

        for (int i = 1; i<=12; i++){
            salida += n + " X " + i + " = " + (i*n) + "\n";
        }
        JOptionPane.showMessageDialog(null, salida);
    }
}

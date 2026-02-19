import javax.swing.JOptionPane;

public class Metodos2 {
    public static void main(String[] args) {
    }
    public static void saludar(){
        JOptionPane.showMessageDialog(null, "Saludar");
    }
    public static void saludar(String Nombre){
        JOptionPane.showMessageDialog(null, "Hola " + Nombre);
    }
    public static double suma (double a, int b){
        return a + b;
    }
}

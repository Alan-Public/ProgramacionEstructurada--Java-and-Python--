import javax.swing.JOptionPane;
public class Metodos {
    public static void main(String[] args) {
        /*  
        Pequeno programa que hace una suma y te reciba con un saludo
        */
        int num1 = 0, num2 = 0;

        saludo();

        num1 = solicitarNumero();
        num2 = solicitarNumero();
    
        JOptionPane.showMessageDialog(null, "El resultado de la suma es: " + suma(num1, num2));    
    }

    public static int suma(int a, int b) {
        return a + b;
    }
    public static void saludo() {
        JOptionPane.showMessageDialog(null, "Bienvenido a los metodos en java");
    }
    public static int solicitarNumero() {
        return Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
    }
}

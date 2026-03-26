package excepciones;

public class DivisionCeroException {
    public static void main(String[] args) {
        int n1, n2, r;

        try {
            n1 = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Ingrese el primer número: "));
            n2 = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Ingrese el segundo número: "));

            r = n1/n2;

            javax.swing.JOptionPane.showMessageDialog(null, "El resultado de la división es: "+r);
        } catch (ArithmeticException e) {
            javax.swing.JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
}

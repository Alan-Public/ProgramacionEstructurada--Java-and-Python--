import javax.swing.JOptionPane;

public class Factorial {
    public static void main(String[] args) {
        // Declaracion de variables
        String registro = "";
        int numero = 0;
        long factorial = 1;

        // Solicitar un numero al usuario y validar que sea no negativo
        do {
            numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero para calcular su factorial: "));
        } while (numero < 0);

        // Calculo del factorial usando un ciclo for
        for (int i = 2; i <= numero; i++) {
            registro += factorial + "  *  " + i + "  =  ";
            factorial *= i;
            registro += factorial + "\n";
        }

        // Impresion del resultado
        JOptionPane.showMessageDialog(null, "Desglose del calculo del factorial:\n" + registro);
        JOptionPane.showMessageDialog(null, "El factorial de " + numero + " es: " + factorial);
    }
}

package excepciones;
import javax.swing.*;
public class Serie1 {
    public static int solicitarIteracion() {
        int number = 0;
        do {
            try {
                number = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número de iteraciones: "));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido.");
            }
        } while (number<=0);
        return number;
    }
    public static Double solicitarVariable() {
        double x = 0.0;
        do {
            try {
                x = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la variable X: "));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido.");
            }
        } while (x<=0);
        return x;
    }

    public static void CalcularSerie(int n, double x) {
        Double den = 1.0;
        String output = "=== SERIE ===\n";
        Double resultado = 0.0, termino = 0.0;

        for(int i=1; i<=n; i++) {
            resultado = (Math.pow(x, 1.0/i)/den);
            output += x+"^"+3+"/"+(i*3)+"\n"+"-------------- = " + resultado + "\n"+"     "+den+"     \n\n";
            den += 2.0;
            termino += resultado;
        }
        JOptionPane.showMessageDialog(null, output+"\nResultado final: "+termino);
    }

    public static void main(String[] args) {
        CalcularSerie(solicitarIteracion(), solicitarVariable());
    }
}

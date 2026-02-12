import javax.swing.JOptionPane;

public class Ejercicio3 {
    public static void main(String[] args) {
        /* 
        Solicita las ventas diarias de una semana y muestra el total vendido, el día con
        mayor venta y el día con menor venta.
        */

        // Declaracion de variables
        Double dailySales = 0.0, weeklySales = 0.0, maxSale = Double.MIN_VALUE, minSale = Double.MAX_VALUE;

        // Entrada de datos y calculo de venta semanal, venta maxima y venta minima
        for (int i = 1; i <= 7; i++){

            // Validacion de entradas (no se aceptan ventas negativas)
            do {
                dailySales = Double.parseDouble(JOptionPane.showInputDialog("Type the sales of day " + i));
            } while (dailySales < 0);

            weeklySales += dailySales;

            if (dailySales > maxSale){
                maxSale = dailySales;
            }
            if (dailySales < minSale){
                minSale = dailySales;
            }
        }

        // Impresion de resultados
        JOptionPane.showMessageDialog(null, "Weekly Sales: " + weeklySales + "\nMax Sale: " + maxSale + "\nMin Sale: " + minSale);
    }
}

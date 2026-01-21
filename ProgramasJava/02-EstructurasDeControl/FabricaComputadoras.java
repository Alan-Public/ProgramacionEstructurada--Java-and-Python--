public class FabricaComputadoras {
    public static void main(String[] args) {
        /*
        En una fabrica de computadoras se planea ofrecer a los clientes
        un descuento que depende del numero de computadoras que compre.
        Si las computadoras son menos de 5 se les da un 10% de descuento 
        sobre el total de la compra. Si el numero de computadoras es
        mayor o igual a 5 pero menos de 10 se les da un 20% de descuento
        y si son 10 o mas se les da un 40% de descuento. El precio de cada
        computadora es de $11000.
        */

        //Declaracion de variables
        int numComputers = 0;
        double pricePerComputer = 11000.0, finalPrice = 0.0;

        //Entrada de datos
        numComputers = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Enter the number of computers to buy:"));

        //Calculo del precio final con descuento
        if (numComputers < 5 && numComputers > 0) {
            finalPrice = (numComputers * pricePerComputer) * 0.90;
        } else if (numComputers >= 5 && numComputers < 10) {
            finalPrice = (numComputers * pricePerComputer) * 0.80;
        } else if (numComputers >= 10) {
            finalPrice = (numComputers * pricePerComputer) * 0.60;
        } else {
            javax.swing.JOptionPane.showMessageDialog(null, "Error: Invalid number of computers.");
        }

        //Salida de datos
        javax.swing.JOptionPane.showMessageDialog(null, "The final price for " + numComputers + " computers is: $" + finalPrice);
    }
}

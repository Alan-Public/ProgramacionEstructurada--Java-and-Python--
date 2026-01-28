import javax.swing.JOptionPane;

public class TiendaDepartamental {
    public static void main(String[] args) {
        /*
        Una tienda solicita:
        • Monto total de compra
        • Tipo de cliente (1 = normal, 2 = miembro, 3 = empleado)
        • Forma de pago (1 = efectivo, 2 = tarjeta)
        Reglas:
        • Cliente miembro obtiene 10 % de descuento.
        • Empleado obtiene 20 % de descuento.
        • Pago en efectivo obtiene 5 % adicional.
        • Si el monto final supera los $5,000, se aplica un 8 % de impuesto.
        El programa debe:
        • Calcular descuentos según el tipo de cliente
        • Aplicar descuentos acumulables
        • Calcular impuestos si corresponde
        • Mostrar:
        o Subtotal
        o Descuentos aplicados
        o Impuestos

        o Total a pagar
        */

        // Datos de entrada
        double purchase = 0.0, discount = 0.0, tax = 0.0, total = 0.0, subtotal = 0.0;
        int customerType = 0, paymentMethod = 0;
        String output = "";

        purchase = Double.parseDouble(JOptionPane.showInputDialog("Type the total purchase amount:"));
        customerType = Integer.parseInt(JOptionPane.showInputDialog("Type the customer type (1 = normal, 2 = member, 3 = employee):"));
        paymentMethod = Integer.parseInt(JOptionPane.showInputDialog("Type the payment method (1 = cash, 2 = card):")); 

        // Validacion de los datos de entrada
        if (purchase < 0 || customerType < 1 || customerType > 3 || paymentMethod < 1 || paymentMethod > 2) {
            JOptionPane.showMessageDialog(null, "Error, Invalid input values");
            return;
        }else{
            // Calculo de descuentos
            switch (customerType) {
                case 2:
                    discount += purchase * 0.10;
                    break;
                case 3:
                    discount += purchase * 0.20;
                    break;
            }
            if (paymentMethod == 1) {
                discount += purchase * 0.05;
            }
            subtotal = purchase - discount;
            if (subtotal > 5000) {
                tax = subtotal * 0.08;
            }

            total = subtotal + tax;

            output = "Subtotal:" + subtotal + 
                     "\nDiscounts applied:" + discount + 
                     "\nTaxes:" + tax + 
                     "\nTotal to pay:" + total;

            // Mostrar resultados
            JOptionPane.showMessageDialog(null, output);

        }
    }
}

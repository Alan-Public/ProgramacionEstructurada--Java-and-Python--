import javax.swing.JOptionPane;

public class ProgramasConDoWhile {
    public static void main(String[] args) {
        String opcion="", color ="", ticket = "===== Ticket de Compra =====\n";;
        boolean sentinel = true;
        Double subtotal = 0.0, total = 0.0, totalDelDia = 0.0, totalDescuento=0.0;;
        int clientes = 1;

        do {
            opcion = JOptionPane.showInputDialog(null, obtenerMenu());
            
            switch (opcion.toUpperCase()) {
                case "1":
                case "A":
                    subtotal = pedirSubtotal();

                    if (subtotal == -1){
                        ticket += "=============================\n" +
                                  "Total del dia: " + totalDelDia + "\n" +
                                  "Total descuentos: " + totalDescuento + "\n" +
                                  "=============================\n";
                        JOptionPane.showMessageDialog(null, ticket);
                        sentinel = false;
                        break;
                    }

                    color = pedirBolita();
                    total = calcularTotal(subtotal, color);

                    totalDelDia += total;
                    totalDescuento += (subtotal - total);
                    
                    ticket += "Cliente: " + clientes + "\n" +
                    "Subtotal: " + subtotal + "\n" +
                    "Descuento : " + (subtotal - total) + "\n" +
                    "Total a pagar: " + total + "\n";

                    clientes++;
                    
                    break;
                case "2":
                case "B":
                    JOptionPane.showMessageDialog(null, "Salir");
                    sentinel = false;
                break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
        }
        } while (sentinel);
    }
    
    public static String obtenerMenu(){
        return "===== Menu General =====\n"+
                "1/A)Descuento por bolita\n"+
                "2/B)Salir\n"+
                "Elegir Opcion: "
                ;
    } 

    public static Double calcularTotal (Double subtotal, String color){
        Double total = 0.0;

        if (color.equals("rojo")){
            total = subtotal * 0.60;
        }
        else if (color.equals("amarillo")){
            total = subtotal * 0.85;
        }
        else if (color.equals("blanco")){
            total = subtotal;
        }
        return total;
    }

    public static Double pedirSubtotal(){
        Double subtotal = 0.0;
        do {
            subtotal = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el subtotal: "));
            if (subtotal == -1){
                return subtotal;
            }
        } while (subtotal <= 0);
        return subtotal;
    }

    public static String pedirBolita(){
        String color = "";
        do {
            color = JOptionPane.showInputDialog(null, "Ingrese el color de la bolita (rojo, amarillo, blanco): ").toLowerCase();
        } while (!color.equals("rojo") && !color.equals("amarillo") && !color.equals("blanco"));
        return color;
    }
}
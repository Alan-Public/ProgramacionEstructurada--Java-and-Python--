import javax.swing.JOptionPane;
/*
    Crea un programa que solicite el nombre del cliente
    pide la cantidad de productos comprados,
    pide el precio de cada producto, clcule el total y aplique un descuento

    10% si el total es mayor a 1000
    5% si el total es mayor a 500

    Mostrar el total final
    Debe:
    Validar que cantidades y precio sean positivos
    */
public class Ventas {
    private static double total = 0.0;

    public static void inicio(){
        String nombre;
        nombre = nombreCliente();
        precioProductos(cantidadProductos());
        descuento();
        imprimir(nombre, total);
        
    }

    private static void imprimir(String nombre, Double total){
        JOptionPane.showMessageDialog
        (null, "=== TICKET ===\n"+"Cliente: " + nombre + "\nTotal: "+total);
    }

    private static String nombreCliente(){
        String nombre = "";
         
        do {
            nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        } while (nombre == null || nombre.length()>10 || nombre.length()<1 || !validarNombre(nombre));

        nombre = nombre.trim();

        return nombre;
    }

    private static int cantidadProductos(){
        int cantidad=0;
        do {
            try {
                cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos comprados:"));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida de productos");
            }
        } while (cantidad<=0);
        return cantidad;
    }

    private static void precioProductos(int cantidad){
        double precio = 0.0;
        for(int i = 1; i<=cantidad; i++){
            do {
                try {
                    precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el valor del producto "+i));
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida");
                }
            } while (precio<=0);
            total += precio;
        }
    }

    private static void descuento(){
        if(total>1000){
            total -= total*0.1;
        }
        else if(total>50){
            total -= total*0.05;
        }
    }

    private static boolean validarNombre(String nombre){
        for(int i = 0; i<nombre.length();i++){
            if(Character.isDigit(nombre.charAt(i))){
                return false;
            }
        }
        return true;
    }
}


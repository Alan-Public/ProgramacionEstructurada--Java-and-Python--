import javax.swing.*;
public class Banco {
    // Declaramos el saldo como una variable estática para que sea accesible desde todos los métodos sin necesidad de crear una instancia de la clase Banco.
    private static double saldo = 0.0;

    // Metodo inicio que muestra el menu y llama a los metodos correspondientes segun la opcion elegida por el usuario
    public static void inicio(){
        // Declaracion de variables
        int opcion=0;
        String menu = "==== BIENVENIDO AL BANCO ====\n"+
                        "1) Consultar saldo\n"+
                        "2) Depositar Dinero\n"+
                        "3) Retirar Dinero\n"+
                        "4) Salir";

        //Preguntamos al usuario que opcion desea elegir y validamos que sea una opcion valida, si no lo es, se le muestra un mensaje de error y se le vuelve a preguntar hasta que ingrese una opcion valida
        do {
            try {
                opcion =Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
            }
        } while (opcion<0 || opcion>4);

        // Segun la opcion elegida por el usuario, se llama al metodo correspondiente
        switch (opcion) {
            case 1:
                JOptionPane.showMessageDialog(null, "Su saldo actual es: "+consultarSaldo());
                inicio();
                break;
            case 2:
                depositarDinero();
                break;
            case 3:
                retirarDinero();
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "Regrese pronto");
                break;
        
            default:
                JOptionPane.showMessageDialog(null, "Elegir una opcion valida");
                break;
        }
    }

    // Metodo para consultar el saldo actual, devuelve el valor del saldo
    private static double consultarSaldo(){
        return saldo;
    }

    // Metodo para depositar dinero
    private static void depositarDinero(){
        double deposito=0.0;
        String tipoDeOperacion = "deposito";

        // Preguntamos al usuario la cantidad a depositar y validamos que sea una cantidad valida, si no lo es, se le muestra un mensaje de error y se le vuelve a preguntar hasta que ingrese una cantidad valida
        do {
            try {
                deposito = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad a depositar"));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida para depositar");
            }
        } while (deposito<=0);

        // Llamamos al metodo salida para mostrar el mensaje de deposito exitoso y el saldo actual
        salida(tipoDeOperacion, deposito);
    }

    // Metodo para retirar dinero
    private static void retirarDinero(){
        double retiro=0.0;
        String tipoDeOperacion = "retiro";

        // Preguntamos al usuario la cantidad a retirar y validamos que sea una cantidad valida y que no sea mayor al saldo actual, si no lo es, se le muestra un mensaje de error y se le vuelve a preguntar hasta que ingrese una cantidad valida
        do {
            try {
                retiro = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad para retirar"));
                if (retiro>=saldo) {
                    JOptionPane.showMessageDialog(null, "No tiene suficiente saldo para retirar esa cantidad");
                    retiro=0.0;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida para retirar");
            }
        } while (retiro<=0);

        // Llamamos al metodo salida para mostrar el mensaje de retiro exitoso y el saldo actual
        salida(tipoDeOperacion, retiro);
    }

    // Metodo para mostrar el mensaje de deposito o retiro exitoso y el saldo actual
    private static void salida(String tipoDeOperacion, double cantidad) {

        // Segun el tipo de operacion validado por un if, se realiza el deposito o retiro y se muestra el mensaje correspondiente
        if (tipoDeOperacion.equals("deposito")) {
            saldo += cantidad;
            JOptionPane.showMessageDialog(null, "Deposito exitoso\n"+"Su saldo actual es: "+consultarSaldo());
        } else if (tipoDeOperacion.equals("retiro")) {
            saldo -= cantidad;
            JOptionPane.showMessageDialog(null, "Retiro exitoso\n"+"Su saldo actual es: "+consultarSaldo());
        }
        inicio();
    }
}

import javax.swing.*;
public class Ejercicio1 {
    public static void main(String[] args) {
        /*  
        Solicita un número entero positivo y muestra su tabla de multiplicar del 1 al
        10. Si el número no es válido, vuelve a solicitarlo. */

        // Declaracion de variables
        int number = 0, option = 0;
        String output = "=== Multiplication Table ===\n";
        String menu = "=== Menu ===\n1. Show multiplication table\n2. Exit";
        boolean sentinel = true;

        // Mostramos el menu validfando la opcion y el numero ingresado
        do {
            option = Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (option) {
                //Opcion de la multiplicacion
                case 1:
                    // Validacion del numero ingresado
                    do {
                     number = Integer.parseInt(JOptionPane.showInputDialog("Type a positive and integer number: "));
                    } while (number <= 0);

                    // Creacion de la tabla de multiplicar
                    for (int i = 1; i<=10; i++){
                        output += i + " x " + number + " = " + (i*number) + "\n";
                    }

                    // Imprimir resultados
                    JOptionPane.showMessageDialog(null, output);
                    break;
                // Opcion de salida del programa
                case 2:
                    sentinel = false;
                    JOptionPane.showMessageDialog(null, "Exiting the program...");
                    break;
                // Opcion invalida
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option, type a correct option");
                    break;
            }
        } while (sentinel);
    }
}
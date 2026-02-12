import javax.swing.*;
public class Ejercicio5 {
    public static void main(String[] args) {
        /*
        Solicita dos números enteros y muestra todos los números primos que se
        encuentren dentro de ese rango.
        */

        // Declaracion de variables
        int num1 = 0, num2 = 0;
        String output = "=== Prime Numbers in Range ===\n";

        // Validacion de entradas
        do {
            num1 = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Type the first integer number: "));
            num2 = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Type the second integer number: "));
        } while (num1 <= 0 || num2 <= 0 || num1 >= num2);

        // Busqueda de numeros primos en el rango
        for (int i = num1; i <= num2 ; i++){
            if(i == 1){
                continue;
            }

            // Boolean para validar si el numero es primo o no
            boolean sentinela = true;

            for(int j = 2; j<= Math.sqrt(i); j++){
                if (i % j == 0){
                    // Se declara false para indicar que el numero no es primo
                    sentinela = false;
                    continue;
                }
            }
            // Si sentinela es true, el numero es primo y se agrega a la salida
            if (sentinela){
                output += i + "\n";
            }
            
        }
        // Impresion de resultados
        javax.swing.JOptionPane.showMessageDialog(null, output);
    }
}

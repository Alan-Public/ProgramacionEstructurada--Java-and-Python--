import javax.swing.*;
public class Ejercicio4 {
   public static void main(String[] args) {
    /* 
    Realiza una encuesta a 10 personas con las opciones: Excelente, Bueno,
    Regular y Malo. Muestra el total de respuestas por opción.
    */

    // Declaracion de varibales 
    String response = "", output = "=== Survey Results ===\n";
    int excellent = 0, good = 0, regular = 0, bad = 0;

    // Entrada de datos y conteo de respuestas
    for (int i = 1; i <= 10; i++){
        response = javax.swing.JOptionPane.showInputDialog("Type your response for the survey: \n1. Excellent\n2. Good\n3. Regular\n4. Bad");
        switch (response){
            case "1":
                excellent++;
                break;
            case "2":
                good++;
                break;
            case "3":
                regular++;
                break;
            case "4":
                bad++;
                break;
            // En caso de que la respuesta no sea valida, se muestra mensaje de error
            default:
                javax.swing.JOptionPane.showMessageDialog(null, "Invalid response");
                i--;
        }
    }

    // Imresion de resultados
    output += "Excellent: " + excellent + "\nGood: " + good + "\nRegular: " + regular + "\nBad: " + bad;
    javax.swing.JOptionPane.showMessageDialog(null, output);
   } 
}

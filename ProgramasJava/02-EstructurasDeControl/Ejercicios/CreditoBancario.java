import javax.swing.JOptionPane;

public class CreditoBancario {
    public static void main(String[] args) {
        /*
        Un banco analiza solicitudes de crédito considerando:
        • Ingreso mensual
        • Antigüedad laboral (en años)
        • Historial crediticio (1 = bueno, 2 = regular, 3 = malo)
        Reglas:
        • Crédito aprobado si:
        o Ingreso ≥ $12,000
        o Antigüedad ≥ 2 años
        o Historial ≠ malo
        • Crédito condicionado si:

        o Ingreso ≥ $8,000
        o Antigüedad ≥ 1 año
        o Historial = regular
        • En cualquier otro caso → crédito rechazado
        Si el ingreso es mayor a $25,000, indicar:
        “Cliente candidato a crédito premium”.
        El sistema debe mostrar:
        • Resultado de la evaluación
        • Tipo de crédito asignado
        */

        // Datos de entrada
        double monthlyIncome = 0.0;
        int antiquity = 0, creditHistory = 0;

        monthlyIncome = Double.parseDouble(JOptionPane.showInputDialog("Type the monthly income:"));
        antiquity = Integer.parseInt(JOptionPane.showInputDialog("Type the job antiquity:"));
        creditHistory = Integer.parseInt(JOptionPane.showInputDialog("Type the credit history (1 = good, 2 = regular, 3 = bad):"));

        // Evaluacion de datos 
        if (monthlyIncome < 0 || antiquity < 0 || creditHistory < 1 || creditHistory > 3) {
            JOptionPane.showMessageDialog(null, "Error, Invalid input values");
            return;
        }else{
            if(monthlyIncome >= 12000 && antiquity >= 2 && creditHistory != 3){
                if (monthlyIncome > 25000) {
                    JOptionPane.showMessageDialog(null, "Credit approved\nMessage: Premium credit candidate");
                }else{
                    JOptionPane.showMessageDialog(null, "Credit approved");
                }
            }else if(monthlyIncome >= 8000 && antiquity >= 1 && creditHistory == 2){
                JOptionPane.showMessageDialog(null, "Credit conditioned");
            }else{
                JOptionPane.showMessageDialog(null, "Credit rejected");
            }
        }
    }
}

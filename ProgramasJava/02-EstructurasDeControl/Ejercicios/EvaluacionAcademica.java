import javax.swing.*;

public class EvaluacionAcademica{
    public static void main(String[] args) {
        /*
        Una universidad evalúa a sus alumnos considerando los siguientes datos:
        • Calificación del primer parcial
        • Calificación del segundo parcial
        • Calificación del proyecto final
        El sistema debe:
        • Calcular el promedio final.
        • Determinar el estatus del alumno según las reglas:
        o Aprobado: promedio ≥ 70 y proyecto ≥ 60
        o Extraordinario: promedio entre 50 y 69
        o Reprobado: promedio < 50

        Además:
        • Si el promedio es mayor o igual a 95, mostrar el mensaje “Alumno con excelencia
        académica”.
        El programa deberá mostrar:
        • Promedio final
        • Estatus académico
        • Mensaje adicional si aplica
        */

        // Datos de entrada
        double partial1 = 0.0, partial2 = 0.0, finalProject = 0.0, average = 0.0;

        partial1 = Double.parseDouble(JOptionPane.showInputDialog("Type the grade of the first partial exam:"));
        partial2 = Double.parseDouble(JOptionPane.showInputDialog("Type the grade of the second partial exam:"));
        finalProject = Double.parseDouble(JOptionPane.showInputDialog("Type the grade of the final project:"));

        // Calculo del promedio
        average = (partial1 + partial2 + finalProject) / 3;

        // Determinacion del estatus academico
        if (average < 0 || average > 100) {
            JOptionPane.showMessageDialog(null, "Error, Invalid grades");
            return;
        } else{
            if (average >= 95 && finalProject >= 60) {
                JOptionPane.showMessageDialog(null, "Final Average: " + average + "\nStatus: Approved\nMessage: Student with academic excellence");
            }else if (average >= 70 && average < 95 && finalProject >= 60) {
                JOptionPane.showMessageDialog(null, "Final Average: " + average + "\nStatus: Approved");   
            } else if (average >= 50 && average < 70) {
                JOptionPane.showMessageDialog(null, "Final Average: " + average + "\nStatus: Extraordinary");
            } else{
                JOptionPane.showMessageDialog(null, "Final Average: " + average + "\nStatus: Failed.");
            }
        }
    }
}

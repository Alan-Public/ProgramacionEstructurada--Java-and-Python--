import javax.swing.JOptionPane;
public class VerificacionAprobado {
    public static void main(String[] args) {
        // Declaracion de variables
        double promedio = 0.0, calif1 = 0.0, calif2 = 0.0, calif3 = 0.0;

        //Solicitar calificaciones y calcular promedio
        calif1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la primera calificacion:"));
        calif2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la segunda calificacion:"));
        calif3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la tercera calificacion:"));   

        promedio = (calif1 + calif2 + calif3) / 3;
        
        //Verificar si el alumno esta aprobado
        if (promedio >= 7.0 && promedio <=10.0){
            if (promedio >=7.1 && promedio <=7.5){ 
                JOptionPane.showMessageDialog(null, "El alumno esta aprobado con un promedio bajo de: " + promedio);
            } else if (promedio >=7.6 && promedio <=8.7){
                JOptionPane.showMessageDialog(null, "El alumno esta aprobado con un promedio medio de: " + promedio);
            } else
                JOptionPane.showMessageDialog(null, "El alumno esta aprobado con un promedio alto de: " + promedio);
        } else if (promedio >=0.0 && promedio <7.0){
            JOptionPane.showMessageDialog(null, "El alumno esta reprobado con un promedio de: " + promedio);
        } else {
            JOptionPane.showMessageDialog(null, "Error: El promedio calculado es invalido.");
        }
    }
}

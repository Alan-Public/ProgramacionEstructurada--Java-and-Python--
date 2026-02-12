import javax.swing.JOptionPane;

public class SueldoDoble {
    public static void main(String[] args) {
        /*Calcular el sueldo de un empleado, 
        solicitar el nombre del empleado, 
        horas trabajadas y cuota por hora.
        
        El sueldo se calcula de la siguiente
        forma: si el numero de horas trabajadas
        es mayor que 40, el excedente de 40 se 
        paga al doble de la cuota por hora.
        
        En caso que no ser mayor que 40, se
        paga la cuota por hora normalmente.
        
        Se debe mostrar el nombre del empleado, 
        las horas trabajadas, horas extras y 
        el sueldo. */

        //Declaracion de variables
        String name = "";
        int hoursWorked = 0, extraHours = 0;
        double ratePerHour = 0.0, salary = 0.0;

        //Entrada de datos
        name = JOptionPane.showInputDialog("Type the employee's name:");
        hoursWorked = Integer.parseInt(JOptionPane.showInputDialog("Enter the hours worked"));
        ratePerHour = Double.parseDouble(JOptionPane.showInputDialog("Enter the rate per hour:"));

        //Calculo de sueldo
        if (hoursWorked > 40 ) {
            extraHours = hoursWorked - 40;
            salary = (40 * ratePerHour) + (extraHours * ratePerHour * 2);
        } else if (hoursWorked > 0 && hoursWorked <= 40) {
            salary = hoursWorked * ratePerHour;
        }else{
            JOptionPane.showMessageDialog(null, "Error");
        }

        //Salida de datos
        JOptionPane.showMessageDialog(null, "Employee: " + name + "\nHours Worked: " + hoursWorked + "\nExtra Hours: " + (hoursWorked > 40 ? hoursWorked - 40 : 0) + "\nSalary: " + salary);
    }
}   
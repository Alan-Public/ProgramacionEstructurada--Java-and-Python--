/*
Una empresa necesita un sistema que calcule el
sueldo final de un empleado con base en su 
salario base, horas extra y bonos.

El programa debe mostrar en menu las siguientes 
opciones:
- Calcular sueldo
- Mostrar desglose
- Salir
*/

import javax.swing.JOptionPane;

public class SistemaEmpleados {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        mostrarMenu();
    }

    public static void mostrarMenu(){
        String menu = "==== Menu =====\n 1) Calcular sueldo\n 2) Mostrar Desglose\n 3) Salir\n Eilga una opcion";
        int opcion = 0;

        while(true){
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
                continue;
            }

            switch (opcion) {
            case 1:
                double sueldo = solicitarSueldo();
                JOptionPane.showMessageDialog(null, "SUELDO TOTAL: $"+calculoSueldoTotal(sueldo, solicitarHorasExtra(), solicitarBonos(sueldo)));
                break;
            case 2:JOptionPane.showMessageDialog(null, desgloseSueldo());
                break;
            case 3: JOptionPane.showMessageDialog(null, "Gracias por usar el sistema");
                    return;
            default: JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
        }
        }

        
    }

    public static int solicitarHorasExtra(){
        int horasExtra;
        while(true){
            try {
                horasExtra = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de horas extra trabajadas:"));
                if(horasExtra < 0){
                    JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida de horas extra");
                    continue;
                }
                return horasExtra * 100;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida de horas extra");
            }
        }
    }

    public static double solicitarBonos(double salarioBase){
        return (salarioBase>500)?salarioBase*0.1:salarioBase*0.05;
    }

    public static double solicitarSueldo(){
        double sueldo;
        while (true){
            try {
                sueldo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto total de sueldo"));
                if (sueldo > 0){
                    return sueldo;
                }else{
                    JOptionPane.showMessageDialog(null, "El bono debe ser una cantidad positiva");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una cantidad valida");
            }
        }
    }

    public static String desgloseSueldo(){
        double sueldo = solicitarSueldo();
        return "==== DESGLOSE ====\n"+
                "Sueldo: $" + sueldo +
                "\nHoras Extra: $" + solicitarHorasExtra()+
                "\nBonos: $" + solicitarBonos(sueldo)+
                "\nSueldo total: $"+ calculoSueldoTotal(sueldo, solicitarHorasExtra(), solicitarBonos(sueldo));
    }

    public static double calculoSueldoTotal(double sueldo, double horasExtra, double bonos){
        return sueldo + horasExtra + bonos;
    }
}

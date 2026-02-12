import javax.swing.JOptionPane;

public class programasConWhile {
    public static void main(String[] args) {
        String opcion="";
        boolean sentinel = true;

        /*  Una compañía de seguros tiene contratados a n vendedores. Cada uno hace tres ventas a la
        semana. Su política de pagos es que un vendedor recibe un sueldo base y un 10% extra por
        comisiones de sus ventas. El gerente de su compañía desea saber cuánto dinero obtendrá
        en la semana cada vendedor por concepto de comisiones por las tres ventas realizadas, y
        cuanto tomando en cuenta su sueldo base y sus comisiones. */

        // Declaracion de Variables
        String output="";
        int sellers = 0, numberOfSales = 0;
        double baseSalary = 0.0, sale = 0.0, totalSalary = 0.0, comision = 0.0;

        // Inicio del ciclo  para el menu
        do {
            opcion = JOptionPane.showInputDialog(null, crearMenu());
            
            switch (opcion.toUpperCase()) {
                case "1":
                case "A":
                    // Pedir datos de entrada con validacion de ciclo do-while
                    do {
                        sellers = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of sellers"));
                        baseSalary = Double.parseDouble(JOptionPane.showInputDialog("Enter the base salary for each seller"));
                    } while (sellers <= 0 || baseSalary <= 0);

                    // Pedir montos de ventas  y acumularlos. Validacion de ciclo for para las ventas
                    while(sellers > 0){
                        numberOfSales = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of sales for the seller " + sellers));
                        for(int i = 1; i <= numberOfSales; i++){
                            sale = Double.parseDouble(JOptionPane.showInputDialog("Enter the amount of sale number " + (i) + " for the seller " + sellers));
                            if(sale<=0){
                                JOptionPane.showMessageDialog(null, "Invalid sale");
                                i--;
                            }
                            comision += sale * 0.10;
                        }
                        sellers--;
                    }
                    // Suma final del salario total
                    totalSalary = baseSalary+comision;

                    // Datos de salida
                    output += "Seller number -" + sellers + "\n" +
                            "Sales' comision = " + comision + "\n" +
                            "Total Salary = "+ totalSalary;

                    JOptionPane.showMessageDialog(null, output);
                    break;
                case "2":
                case "S":
                    // Mensaje de salida
                    JOptionPane.showMessageDialog(null, "Exit");
                    sentinel = false;
                    
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid Option");
        }
        } while (sentinel);
    }
    public static String crearMenu(){

        // Creacion del menu principal
        return"===== General Menu =====\n"+
                "1/A)Salary definition\n"+
                "2/S)Exit\n"+
                "Choose option: "
                ;
    }
}

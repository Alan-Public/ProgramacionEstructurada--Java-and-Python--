import javax.swing.*;

public class programasConFor{
    public static void main(String[] args) {
        int n = 0;
        double prom = 0.0, cal = 0.0;
        
        String menu="", opcion="";
        boolean sentinel = true;

        menu = "===== Menu General =====\n"+
                "1/A)Promedio\n"+
                "4/S)Salir\n"+
                "Elegir Opcion: "
                ;

        opcion = JOptionPane.showInputDialog(null, menu);
        do {
            switch (opcion.toUpperCase()) {
                case "1":
                case "A":
                    n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de calificaciones"));

                    if(n<=0){
                        JOptionPane.showMessageDialog(null, "Numero invalido");;
                    }else{
                        for(int i = 1; i<=n; i++){
                            cal = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la calificacion numero "+ i));
                            
                            if (cal >= 0 && cal <=10){
                                prom += cal;
                            }else{
                                JOptionPane.showMessageDialog(null, "Calificacion Invalida, Ingrese otra calificacion");
                                i--;
                            }
                        }

                        JOptionPane.showMessageDialog(null, "El promedio es: " + (prom/n));
                        prom=0;
                    }
                    break;
                        
                case "4":
                case "S":
                    JOptionPane.showMessageDialog(null, "Salir");
                    sentinel = false;
                    
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion no valida");
                    return;
        }
        } while (sentinel);
    }
}
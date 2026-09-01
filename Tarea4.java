import javax.swing.JOptionPane;

public class Tarea4 {

    public static void main(String[] args) {
        inicio();
    }
    
    public static double[] arrOriginal = new double[solicitarTamano()];

    public static void inicio(){
        llenarArreglo(arrOriginal);
        revisarNumero(arrOriginal, solicitarNumero());
    }

    public static int solicitarTamano(){
        int valor = 0;
        while(true){
            try {
                valor=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de elementos"));
                if (valor<=0){
                    JOptionPane.showMessageDialog(null, "Ingrese un numero mayor a 0");
                }else{
                    return valor;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido");
            }
        }
    }

    public static double solicitarValores(int posicion){
        double valor = 0;
        while(true){
            try {
                valor=Double.parseDouble(JOptionPane.showInputDialog("Ingrese el valor numero " + (posicion + 1)));
                if (valor<0.0){
                    JOptionPane.showMessageDialog(null, "Ingrese un numero mayor a 0");
                }else{
                    return valor;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido");
            }
        }
    }

    public static void llenarArreglo(double[] arr){
        int i = 0;

        while(i<arr.length){
            arr[i] = solicitarValores(i);
            i++;
        }
    }

    public static double solicitarNumero(){
        double numero = 0;
        while(true){
            try {
                numero=Double.parseDouble(JOptionPane.showInputDialog("Ingrese el numero"));
                if (numero<0.0){
                    JOptionPane.showMessageDialog(null, "Ingrese un numero mayor a 0");
                }else{
                    return numero;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido");
            }
        }
    }

    public static void revisarNumero(double[] arr, double numero){

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == numero){
                JOptionPane.showMessageDialog(null, "Numero encontrado en la posicion "+ i);
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Numero no encontrado. Vuelva a Intentar");
        revisarNumero(arr, solicitarNumero());
    }
    
}
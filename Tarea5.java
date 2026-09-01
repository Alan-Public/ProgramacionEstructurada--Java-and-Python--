import javax.swing.JOptionPane;

public class Tarea5 {

    public static void main(String[] args) {
        inicio();
    }
    
    public static double[] arr1 = new double[solicitarTamano()];
    public static double[] arr2 = new double[arr1.length];
    public static double[] arr3 = new double[arr1.length];

    public static void inicio(){
        llenarArreglo(arr1);
        llenarArreglo(arr2);

        multiplicarArreglos(arr1, arr2, arr3);

        JOptionPane.showMessageDialog(null, "El array 1 es: " + imprimirArreglo(arr1) + "\nEl array 2 es: " + imprimirArreglo(arr2) + "\nEl array 3 es: " + imprimirArreglo(arr3));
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

    public static void llenarArreglo(double[] arr){
        int i = 0;

        while(i<arr.length){
            arr[i] = Math.random()*100;
            i++;
        }
    }

    public static void multiplicarArreglos(double[] arr1, double[] arr2, double[] arr3){
        int j = arr1.length - 1;
        for (int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i] * arr2[j];
            j--;
        }
    }

    public static String imprimirArreglo(double[] arr){
        String salida = "[";

        for(int i = 0; i < arr.length ; i++){
            if (i == arr.length - 1)
                salida+= arr[i];
            else
                salida+= arr[i] + ", ";
        }
        salida+="]";

        return salida;
    }
}

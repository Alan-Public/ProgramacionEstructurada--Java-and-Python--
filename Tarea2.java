import javax.swing.JOptionPane;

public class Tarea2 {
    /*
    Almacenar n numeros en un vector,
    elevar al cuadrado cada valor almacenado
    en el vector, almacenar el resultado en otro vector.
    Imprrimir el vector original
    y el vector resultante
    */
    public static void main(String[] args) {
        inicio();
    }
    public static double[] arrOriginal = new double[solicitarTamano()];
    public static double[] arrCuadrados = new double[arrOriginal.length];

    public static void inicio(){
        llenarArreglo(arrOriginal);
        calcularCuadrados(arrOriginal, arrCuadrados);

        JOptionPane.showMessageDialog(null, "El array original es: " + imprimirArreglo(arrOriginal) + "\nEl array de cuadrados es: " + imprimirArreglo(arrCuadrados));
    }
    public static int solicitarTamano(){
        int valor = 0;
        while(true){
            try {
                valor=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de valores"));
                if (valor<=0 || valor>20){
                    JOptionPane.showMessageDialog(null, "Ingrese un numero mayor a 0 o menor a 20");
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

    public static void calcularCuadrados(double[] arrOriginal, double[] arrCuadrados){
        for (int i = 0; i < arrOriginal.length; i++) {
            arrCuadrados[i] = Math.pow(arrOriginal[i], 2);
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

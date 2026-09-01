import javax.swing.JOptionPane;

public class Tarea3 {
    /*
    Almacenar como maximo 20 nuemros en un vector
    imprimir cuantos son ceros, cuantos son negativos,
    cuanto positivos, imprimir la suma de negativos y positivos
    */

    public static void main(String[] args) {
        inicio();
    }
    public static double[] arrOriginal = new double[solicitarTamano()];

    public static void inicio(){
        llenarArreglo(arrOriginal);

        JOptionPane.showMessageDialog(null, "El array original es: " + imprimirArreglo(arrOriginal) + 
                                            "\nEl numero de ceros es: " + contarTipos(arrOriginal)[2] + 
                                            "\nEl numero de negativos es: " + contarTipos(arrOriginal)[1] + 
                                            "\nEl numero de positivos es: " + contarTipos(arrOriginal)[0] + 
                                            "\nLa suma de negativos es: " + sumarTipos(arrOriginal)[1] + 
                                            "\nLa suma de positivos es: " + sumarTipos(arrOriginal)[0]);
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
                return valor;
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

    public static int[] contarTipos(double[] arr){
        int[] tipos = new int[3];

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0){
                tipos[0]++;
            }
            else if(arr[i]<0){
                tipos[1]++;
            }
            else{
                tipos[2]++;
            }
        }

        return tipos;
    }
    public static int[] sumarTipos(double[] arr){
        int[] suma = new int[2];

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0){
                suma[0]+=arr[i];
            }
            else if(arr[i]<0){
                suma[1]+=arr[i];
            }
        }

        return suma;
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

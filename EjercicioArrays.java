import javax.swing.JOptionPane;

public class EjercicioArrays {
    /*
    Calcular el romedio de n valores almacenados
    en un vector. determinar ademas cuantos son 
    mayres que el promedio, imprimir el promedio
    el numero de datos mayores que el promedio y los datos mayores que el promedio.
    */
   public static void main(String[] args) {
    inicio();
   }

    public static void inicio(){
        int tamanoArray = solicitarTamano();
        double[] arregloPrincipal = new double[tamanoArray];

        llenarArreglo(arregloPrincipal);
        double promedio = promedio(arregloPrincipal);
        int numeroMayores = numeroMayor(arregloPrincipal, promedio);

        JOptionPane.showMessageDialog(null, "El promedio es: " + promedio + 
                                                            "\nEl numero de datos mayores que el promedio es: " + numeroMayores + 
                                                            "\nLos datos mayores que el promedio son: " + datosMayores(arregloPrincipal, promedio));
    }
    public static int solicitarTamano(){
        int valor = 0;
        while(true){
            try {
                valor=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de valores"));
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

    public static double promedio(double[] array){
        double promedio = 0.0;

        for(int i = 0; i<array.length; i++){
            promedio+= array[i];
        }

        return promedio/array.length;
    }

    public static int numeroMayor(double[] arr, double promedio){
        int mayores=0;
        for(int i = 0; i<arr.length;i++){
            if(arr[i]>promedio){
                mayores+=1;
            }
        }
        return mayores;
    }

    public static String datosMayores(double[] arr, double promedio){
        String datosMayores = "";
        for(int i = 0; i<arr.length;i++){
            if(arr[i]>promedio){
                datosMayores += arr[i] + " ";
            }
        }
        return datosMayores;
    }
}


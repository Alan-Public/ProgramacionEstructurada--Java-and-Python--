import javax.swing.JOptionPane;

public class Tarea1 {
    /*
    Llenar un vector como maximo de 20 elementos
    Imprimir la posicion y el valor del elemento mayor del vector
    Que no se puedan repetir los valores dentro del vector
     */
    public static void main(String[] args) {
        inicio();
    }
    public static void inicio(){
        int tamanoArray = solicitarTamano();
        double[] arregloPrincipal = new double[tamanoArray];
    
        llenarArreglo(arregloPrincipal);
        double mayor = numeroMayor(arregloPrincipal);

        JOptionPane.showMessageDialog(null, "El numero mayor es: " + mayor + "\nSu posicion es: " + posicionDelMayor(arregloPrincipal, mayor));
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
            double elemento = solicitarValores(i);
            if(revisarRepetidos(arr, i, elemento)){
                JOptionPane.showMessageDialog(null, "Ingrese un numero que no este repetido");
            }else{
                arr[i] = elemento;
                i++;
            }
        }
    }

    public static double numeroMayor(double[] arr){
        double mayor = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > mayor) {
                mayor = arr[i];
            }
        }
        return mayor;
    }

    public static int posicionDelMayor(double[] arr, double mayor){
        int posicion = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == mayor) {
                posicion = i;
            }
        }
        return posicion;
    }

    public static boolean revisarRepetidos(double[] arr, int ultPos, double sigElemento){
        for(int i = 0; i <= ultPos; i++){
            if(arr[i]==sigElemento){
                return true;
            }
        }
        return false;
    }
}

import javax.swing.JOptionPane;

public class Calificaciones{
    /*
    Realizar un programa que capture n calificaciones
    que de promedio
    apronbadas y reprobadas
    */
    public static void main(String[] args) {
        inicio();
    }

    public static void inicio(){
        int tamanoArray = solicitarTamano();
        double[] arregloPrincipal = new double[tamanoArray];

        llenarArreglo(arregloPrincipal);
        desglose(arregloPrincipal);
    }

    public static int solicitarTamano(){
        int valor = 0;
        while(true){
            try {
                valor=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de calficaciones"));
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
            arr[i] = solicitarCalificaciones(i);

            i++;
        }
    }
    public static double solicitarCalificaciones(int posicion){
        double valor = 0;
        while(true){
            try {
                valor=Double.parseDouble(JOptionPane.showInputDialog("Ingrese la calificacion numero " + (posicion + 1)));
                if (valor<0.0 || valor>10.0){
                    JOptionPane.showMessageDialog(null, "Ingrese un numero mayor a 0 o menor a 10");
                }else{
                    return valor;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido");
            }
        }
    }

    public static double promedio(double[] array){
        double promedio = 0.0;

        for(int i = 0; i<array.length; i++){
            promedio+= array[i];
        }

        return promedio/array.length;
    }

    public static int[] AprobYReprob(double[] array){
        int [] aprobYReprob = new int[2];

        for(int i = 0; i<array.length; i++){
            if(array[i]>=7){
                aprobYReprob[0] += 1;
            }else{
                aprobYReprob[1] += 1;
            }
        }
        return aprobYReprob;
    }

    public static void desglose(double[] array){
        String salida = "El promedio es: " + promedio(array) + "\n";
        salida += "El numero de aprobados es: " + AprobYReprob(array)[0] + "\n";
        salida += "El numero de reprobados es: " + AprobYReprob(array)[1] + "\n";
        JOptionPane.showMessageDialog(null, salida);
    }
}
import javax.swing.JOptionPane;

public class DeclaracionArreglos {
    
    public static void  main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int[] v1 = new int[solicitarTamano()];

        int[] v2, v4, v5;

        // v2 = new int[solicitarTamano()];
        int[] v3 = {1, 2, 3, 4, 5};
        v4 = new int[v3.length];
        v5 = v3;
        llenarArreglo(v1);
        imprimir1(v1);
    }

    public static int solicitarTamano(){
        return Integer.parseInt(JOptionPane.showInputDialog("Ingresa el tamano"));
    }

    public static void llenarArreglo(int[] arr){
        int i = 0;

        while(i<arr.length){
            arr[i] = solicitarValores(i);

            i++;
        }
    }

    public static int solicitarValores(int posicion){
        return Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero a colocar en la posicion " + posicion));
    }

    public static void imprimir1(int[] array){
        String salida = "[";

        for(int i = 0; i < array.length ; i++){
            salida+= array[i] + ", ";
        }
        salida+="]";

        JOptionPane.showMessageDialog(null, salida);
    }
    public static void imprimir2(int[] array){
        int i = 0;
        while(i<array.length){
            JOptionPane.showMessageDialog(null, array[i]);

            i++;
        }
    }
    public static void imprimir3(int[] array){
        String salida = "[";
        for (int i : array) {
            salida+= array[i] + ",";
        }
        salida+="]";

        JOptionPane.showMessageDialog(null, salida);
    }
}

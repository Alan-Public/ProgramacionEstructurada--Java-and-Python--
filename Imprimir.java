import javax.swing.JOptionPane;

public class Imprimir {
    // Es un metodo que se llama a si mismo
    // Tiene un caso base (solucion) y caso general o recursivo (llamada la metodo)
    public static void main(String[] args) {
        imprimir(Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de veces a imprimir")));
    }

    public static void imprimir(int n){
        if (n <= 0){
            return;
        }else{
            System.out.println("Hola mundo");
            imprimir(n-1);
        }
    }
}

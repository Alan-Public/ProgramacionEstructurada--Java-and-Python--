import javax.swing.JOptionPane;
/*  
Definicion del problema: Ejercicio 1

Desarrollar un programa que permita trabajar con numeros perfectos mediante
un menu interactivo

Un numero perfecto es aquel que es igual a la suma de sus divisores
sin incluirse a si mismo

6 y 28

Menu:
- Capturar un numero
- Calcular la suma de sus divisores
- Verificar si es numero perfecto
- Mostrar Resultados
- Salir

Restricciones:
- No usar arreglos
- Usar JOPtionPane
- Solo usar metodos

Numero entero positivo.

*/

public class ExamenMetodos {
    public static void main(String[] args) {
        mostrarMenu();
    }

    public static int numeroCapturado;
    public static int sumaDivisionesCapturado;
    public static String esPerfecto;


    public static void mostrarMenu(){
        String menu = "==== Menu =====\n 1) Capturar Numero\n 2) Sumar Divisiones\n 3) Verificar si es numero perfecto\n 4) Mostrar resultados\n 5) Salir\n Eliga una opcion";
        int opcion = 0;

        while(true){
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
                continue;
            }

            switch (opcion) {
            case 1:
                numeroCapturado = capturarNumero();
                continue;
            case 2:
                sumaDivisionesCapturado = sumarDivisores(numeroCapturado);
                continue;
            case 3:
                esPerfecto = verificarNumeroPerfecto(sumaDivisionesCapturado, numeroCapturado);
                JOptionPane.showMessageDialog(null, esPerfecto);
                continue;
            case 4:
                mostrarDesglose();
                continue;
            case 5:
                JOptionPane.showMessageDialog(null, "Fin del programa");
                return;
            default: JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
        }
        }

        
    }

    public static int capturarNumero(){
        int numero;
        while(true){
            try {
                numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero a capturar:"));
                if(numero <= 0){
                    JOptionPane.showMessageDialog(null, "Ingrese un numero positivo");
                    continue;
                }
                return numero;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una numero valido");
            }
        }
    } 

    public static int sumarDivisores(int numero){
        int acumuladorSuma = 0;

        for(int i = 1; i < numero; i++){
            if(numero%i == 0){
                acumuladorSuma += i;
            }
        }
        JOptionPane.showMessageDialog(null, "La suma es: " + acumuladorSuma);
        return acumuladorSuma;
    }

    public static String verificarNumeroPerfecto(int sumaDivisores, int numeroAComprobar){
        if(sumaDivisores == numeroAComprobar){
            return "Es perfecto :)";
        }else{
            return "No es perfecto :(";
        }
    }

    public static void mostrarDesglose(){
        String desglose = "==== DESGLOSE ===="+
                            "\n Numero capturado: " + numeroCapturado +
                            "\n Resultado de la suma de divisores: " + sumaDivisionesCapturado +
                            "\n El numero capturado " + esPerfecto;

        JOptionPane.showMessageDialog(null, desglose);
    }

};

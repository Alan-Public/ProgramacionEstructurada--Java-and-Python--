public class EjercicioRecur {
    // Metodo recursivo que acumule la suma de n calificaciones 
    public static double sumaCalificaciones(double calificaciones, int n) {
        
        if (n == 0) {
            return 0;
        }
        
        return calificaciones + sumaCalificaciones(calificaciones, n - 1);
    }

    public static void main(String[] args) {
        double calificacion = 85.0; // Resultado seria 425.0
        int numeroCalificaciones = 5; 

        System.out.println("La suma de las calificaciones es: " + sumaCalificaciones(calificacion, numeroCalificaciones));
    }
}
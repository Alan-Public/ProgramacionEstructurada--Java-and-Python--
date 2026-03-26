public class Imprimir2 {
    public static void main(String[] args) {
        
    }
    public static void imprDes (int n){
        if(n==1)
            System.out.println(n);

        System.out.println(n);
        imprDes(n-1);
    }

    public static void imprAsc (int n){
        System.out.println();
        
    }
}

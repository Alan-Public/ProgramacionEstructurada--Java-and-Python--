import javax.swing.JOptionPane;

public class ejer1 {
    public static void main(String[] args) {
        int numeroCalif = 0, aprobado = 0, reprobado = 0;
        Double calif = 0.0, totalCalif=0.0, max = 0.0, min = 100.0, numero = 0.0;
        Boolean sentinel1 = true, sentinel2 = true;

        do {
            try {
                do {
                    numeroCalif = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de calificaciones"));
                } while (numeroCalif <= 0 );

                sentinel1 = false;
                
            } catch (NumberFormatException error) {
                JOptionPane.showMessageDialog(null, "Ingresa un numero valido");
            }
        } while (sentinel1);

        
        for(int i = 1; i<=numeroCalif; i ++){
            try {
                do {
                    calif = Double.parseDouble(JOptionPane.showInputDialog("Ingrese una calificacion valida"));
                    if (calif == -1){
                        JOptionPane.showMessageDialog(null, "sin datos");
                        return;
                    }
                } while (calif < -1 || calif > 100);
                numero++;
                totalCalif += calif;
                if(calif>=70){
                    aprobado++;
                }else{
                    reprobado++;
                }
                if(max<calif){
                    max=calif;
                }
                if(min>calif){
                    min=calif;
                }
                if (calif > -1 && calif < 100){
                }
            } catch (NumberFormatException error) {
                JOptionPane.showMessageDialog(null, "Ingresa un numero valido");
                i--;
            }
            if (i==numeroCalif){
                sentinel2 = false;
            }
        }
        
        JOptionPane.showMessageDialog(null, "Cantidad = " + numeroCalif+"\n"+"Promedio = " + (totalCalif/numero)+"\n"+"maxima = " + max +"\n"+"minima = " + min+"\n"+"aprobados = " + aprobado+"\n"+"reprobado = " + reprobado);
        
    }
}

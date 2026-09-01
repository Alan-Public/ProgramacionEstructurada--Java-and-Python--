import javax.swing.*;

public class OperacionesVectores {
    public static void main(String[] args) {
        
    }

    public static void start(){
        int arraySize = requestArraySize();
        double[] firstArray = new double[arraySize];
        double[] secondArray = new double[arraySize];


    }

    public static int requestArraySize(){
        int value = 0;
        while(true){
            try {
                value=Integer.parseInt(JOptionPane.showInputDialog("Type the array's size"));
                if (value<=0){
                    JOptionPane.showMessageDialog(null, "Type a value over 0");
                }else{
                    return value;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Type a valid number");
            }
        }
    }

    public static double[] addMethod(double[] firstArray, double[] secondArray){
        double[] add = new double[firstArray.length];
        for(int i = 0; i<firstArray.length; i++){
            add[i] = firstArray[i] + secondArray[i];
        }
        return add;
    }
}

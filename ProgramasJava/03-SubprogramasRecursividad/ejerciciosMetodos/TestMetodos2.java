import javax.swing.JOptionPane;

public class TestMetodos2 {
    public static void main(String[] args) {
        Metodos2.saludar();
        Metodos2.saludar("Adrian");
        double resultado = Metodos2.suma(5.5, 3);
        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
    }
}

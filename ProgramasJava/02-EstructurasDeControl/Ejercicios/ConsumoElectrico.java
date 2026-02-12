import javax.swing.JOptionPane;

public class ConsumoElectrico {
    public static void main(String[] args) {
        /*
        Una compañía de energía eléctrica desea desarrollar un programa que permita calcular el monto a
        pagar de un usuario doméstico.
        El sistema debe solicitar:
        • Consumo mensual en kilowatts-hora (kWh)
        • Tipo de tarifa:

        o 1 = Básica
        o 2 = Intermedia
        o 3 = Alta
        Reglas de cálculo:
        Tarifa básica
        • Costo por kWh: $0.85
        • Si el consumo es mayor a 250 kWh, aplicar un recargo del 12 %.
        Tarifa intermedia
        • Costo por kWh: $1.25
        • Si el consumo está entre 300 y 500 kWh, aplicar recargo del 10 %.
        • Si el consumo es mayor a 500 kWh, aplicar recargo del 18 %.
        Tarifa alta
        • Costo por kWh: $2.10
        • Si el consumo es mayor a 400 kWh, aplicar recargo del 25 %.
        Condiciones adicionales:
        • Si el monto final supera los $1,500, mostrar el mensaje:
        “Consumo elevado: se recomienda ahorro de energía”.
        • Si el consumo es menor a 100 kWh, mostrar:
        “Usuario con consumo eficiente”.

        El programa deberá mostrar:
        • Tipo de tarifa aplicada
        • Consumo registrado
        • Costo por kWh
        • Recargos aplicados
        • Total a pagar
        • Mensajes adicionales si corresponden
        */

        // Datos de entrada
        double consumptionKWh = 0.0, tariffCost = 0.0, total = 0.0;
        String tariffType = "";

        consumptionKWh =  Double.parseDouble(JOptionPane.showInputDialog("Type the monthly consumption in kWh:"));
        tariffType = JOptionPane.showInputDialog("Type the tariff (basic, intermediate, high): ").toLowerCase();

        if (consumptionKWh < 0) {
            JOptionPane.showMessageDialog(null, "Error, Invalid consumption value");
            return;
        }

        // Calculo del monto a pagar 
        switch (tariffType) {
            case "basic":
                tariffCost = 0.85;
                total = consumptionKWh * tariffCost;
                if (consumptionKWh > 250) {
                    total += total * 0.12;
                }
                JOptionPane.showMessageDialog(null, "Tariff Type: Basic\nConsumption: " + consumptionKWh + " kWh\nCost per kWh: $" + tariffCost + "\nTotal to pay: $" + total);
                break;
            case "intermediate":
                tariffCost = 1.25;
                total = consumptionKWh * tariffCost;
                if (consumptionKWh >= 300 && consumptionKWh <= 500) {
                    total += total * 0.10;
                } else if (consumptionKWh > 500) {
                    total += total * 0.18;
                }
                JOptionPane.showMessageDialog(null, "Tariff Type: Intermediate\nConsumption: " + consumptionKWh + " kWh\nCost per kWh: $" + tariffCost + "\nTotal to pay: $" + total);
                break;
            case "high":
                tariffCost = 2.10;
                total = consumptionKWh * tariffCost;
                if (consumptionKWh > 400) {
                    total += total * 0.25;
                }
                JOptionPane.showMessageDialog(null, "Tariff Type: High\nConsumption: " + consumptionKWh + " kWh\nCost per kWh: $" + tariffCost + "\nTotal to pay: $" + total);
            default:
                break;
        }

        // Mensajes adicionales
        if (total > 1500) {
            JOptionPane.showMessageDialog(null, "High consumption, energy saving is recommended");
        }
        if (consumptionKWh < 100) {
            JOptionPane.showMessageDialog(null, "User with efficient consumption");
        }

    }
}

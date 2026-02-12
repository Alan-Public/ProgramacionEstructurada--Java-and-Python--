import javax.swing.JOptionPane;

public class ClasificacionVehiculos {
    public static void main(String[] args) {
        /* 
        El sistema de verificación vehicular solicita:
        • Año del vehículo
        • Tipo de vehículo (1 = particular, 2 = carga, 3 = público)
        • Nivel de emisiones contaminantes
        Reglas:
        • Si el vehículo es particular y tiene emisiones ≤ 50 → Verificación aprobada
        • Si es carga y emisiones ≤ 70 → Verificación aprobada
        • Si es público y emisiones ≤ 60 → Verificación aprobada
        • En cualquier otro caso → Verificación rechazada
        Además:
        • Si el año del vehículo es menor a 2005, mostrar advertencia:
        “Vehículo antiguo, requiere revisión especial”
        El programa debe mostrar:
        • Resultado de la verificación
        • Advertencias si existen
        */

        // Datos de entrada
        int vehicleYear = 0, emissionLevel = 0;
        String vehicleType = "";

        vehicleYear = Integer.parseInt(JOptionPane.showInputDialog("Type the vehicle year:"));
        vehicleType = JOptionPane.showInputDialog("Type the vehicle type (particular, charge, public):").toLowerCase();
        emissionLevel = Integer.parseInt(JOptionPane.showInputDialog("Type the emission level:"));

        // Validacion de los datos de entrada
        if (vehicleYear < 0 || vehicleYear > 2027 || emissionLevel < 0) {
            JOptionPane.showMessageDialog(null, "Error, Invalid input values");
            return;
        }

        // Verificacion vehicular
        if(vehicleYear < 2005){
            JOptionPane.showMessageDialog(null, "Old vehicle, requires special inspection.");
        }

        switch (vehicleType) {
            case "particular":
                if (emissionLevel <= 50) {
                    JOptionPane.showMessageDialog(null, "Vehicle verification approved");
                } else {
                    JOptionPane.showMessageDialog(null, "Vehicle verification rejected.");
                }
                break;
            case "charge":
                if (emissionLevel <= 70) {
                    JOptionPane.showMessageDialog(null, "Vehicle verification approved");
                } else {
                    JOptionPane.showMessageDialog(null, "Vehicle verification rejected.");
                }
                break;
            case "public":
                if (emissionLevel <= 60) {
                    JOptionPane.showMessageDialog(null, "Vehicle verification approved");
                } else {
                    JOptionPane.showMessageDialog(null, "Vehicle verification rejected.");
                }
                break;
        
            default:
                break;
        }
   }
}

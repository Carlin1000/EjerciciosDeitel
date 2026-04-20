package deitel14.interfaz;

import deitel14.negocio.Fecha;
import javax.swing.JOptionPane;

public class PruebaFecha {
    public static void main(String[] args) {
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes (1-12):"));
        if (mes < 1 || mes > 12) {
            JOptionPane.showMessageDialog(null, "Mes inválido. Se estableció en 1.");
        }

        int dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día (1-31):"));
        if (dia < 1 || dia > 31) {
            JOptionPane.showMessageDialog(null, "Día inválido. Se estableció en 1.");
        }

        int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año:"));
        if (anio <= 0) {
            JOptionPane.showMessageDialog(null, "Año inválido. Se estableció en 1.");
        }

        Fecha fecha = new Fecha(mes, dia, anio);

        JOptionPane.showMessageDialog(null, "--- FECHA ---\n" + fecha.toString());
    }
}
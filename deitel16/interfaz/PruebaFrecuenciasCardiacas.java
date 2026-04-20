package deitel16.interfaz;

import deitel16.negocio.FrecuenciasCardiacas;
import javax.swing.JOptionPane;

public class PruebaFrecuenciasCardiacas {
    public static void main(String[] args) {
        String nombre, apellido;
        int mesNacimiento, diaNacimiento, anioNacimiento, anioActual;

        nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido:");

        mesNacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de nacimiento (1-12):"));
        if (mesNacimiento < 1 || mesNacimiento > 12) {
            JOptionPane.showMessageDialog(null, "Mes inválido. Se estableció en 1.");
        }

        diaNacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día de nacimiento (1-31):"));
        if (diaNacimiento < 1 || diaNacimiento > 31) {
            JOptionPane.showMessageDialog(null, "Día inválido. Se estableció en 1.");
        }

        anioNacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año de nacimiento:"));
        if (anioNacimiento <= 0) {
            JOptionPane.showMessageDialog(null, "Año inválido. Se estableció en 1.");
        }

        anioActual = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año actual:"));

        FrecuenciasCardiacas fc = new FrecuenciasCardiacas(nombre, apellido, mesNacimiento, diaNacimiento, anioNacimiento);

        JOptionPane.showMessageDialog(null,
                "--- FRECUENCIAS CARDIACAS ---\n" +
                        fc.toString() +
                        "\nEdad: " + fc.calcularEdad(anioActual) + " años" +
                        "\nFrecuencia cardiaca máxima: " + fc.calcularFrecuenciaMaxima(anioActual) + " ppm" +
                        "\nFrecuencia cardiaca esperada: " + fc.calcularFrecuenciaEsperada(anioActual));
    }
}
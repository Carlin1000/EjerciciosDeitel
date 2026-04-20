package deitel17.interfaz;

import deitel17.negocio.PerfilMedico;
import javax.swing.JOptionPane;

public class PruebaPerfilMedico {
    public static void main(String[] args) {
        String nombre, apellido, sexo;
        int diaNacimiento, mesNacimiento, fechaNacimiento, fechaActual;
        double altura, peso;

        nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido:");
        sexo = JOptionPane.showInputDialog("Ingrese el sexo (M/F):");

        diaNacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día de nacimiento (1-31):"));
        if (diaNacimiento < 1 || diaNacimiento > 31) {
            JOptionPane.showMessageDialog(null, "Día inválido. Se estableció en 1.");
        }

        mesNacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de nacimiento (1-12):"));
        if (mesNacimiento < 1 || mesNacimiento > 12) {
            JOptionPane.showMessageDialog(null, "Mes inválido. Se estableció en 1.");
        }

        fechaNacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año de nacimiento:"));
        if (fechaNacimiento <= 0) {
            JOptionPane.showMessageDialog(null, "Año inválido. Se estableció en 1.");
        }

        fechaActual = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año actual:"));

        altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura en centímetros:"));
        if (altura <= 0) {
            JOptionPane.showMessageDialog(null, "Altura inválida. Se estableció en 0.");
        }

        peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el peso en kilogramos:"));
        if (peso <= 0) {
            JOptionPane.showMessageDialog(null, "Peso inválido. Se estableció en 0.");
        }

        PerfilMedico perfil = new PerfilMedico(nombre, apellido, sexo, diaNacimiento, mesNacimiento, fechaNacimiento,
                altura, peso);

        JOptionPane.showMessageDialog(null,
                "--- PERFIL MÉDICO ---\n" +
                        perfil.toString() +
                        "\nEdad: " + perfil.calcularEdad(fechaActual) + " años" +
                        "\nBMI: " + String.format("%.2f", perfil.calcularBMI()) + " (" + perfil.clasificarBMI() + ")" +
                        "\nFrecuencia cardiaca máxima: " + perfil.calcularFrecuenciaMaxima(fechaActual) + " ppm" +
                        "\nFrecuencia cardiaca esperada: " + perfil.calcularFrecuenciaEsperada(fechaActual));
    }
}
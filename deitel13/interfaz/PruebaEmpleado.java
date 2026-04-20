package deitel13.interfaz;

import deitel13.negocio.Empleado;

import java.util.Scanner;

public class PruebaEmpleado {
    public static void main(String[] args) {
        String nombre, apellido;
        double salario;
        Empleado em1;
        Empleado em2;

        Scanner sc = new Scanner(System.in);

        //Leer variables

        System.out.println("Ingrese nombre del empleado 1: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese apellido del empleado 1: ");
        apellido = sc.nextLine();

        do {
            System.out.println("Ingrese el salario mensual del empleado 1: ");
            salario = Double.parseDouble(sc.nextLine());
            sc.nextLine();
            if (salario <= 0) {
                System.out.println("La cantidad debe ser positiva.");
            }
        } while (salario <= 0);

        em1 = new Empleado(nombre, apellido, salario);

        //Leer datos del empleado 2
        System.out.println("Ingrese nombre del empleado 2: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese apellido del empleado 2: ");
        apellido = sc.nextLine();

        do {
            System.out.println("Ingrese el salario mensual del empleado 2: ");
            salario = Double.parseDouble(sc.nextLine());
            sc.nextLine();
            if (salario <= 0) {
                System.out.println("La cantidad debe ser positiva.");
            }
        } while (salario <= 0);

        //copiar lectura de variables
        em2 = new Empleado(nombre, apellido, salario);

        System.out.println("El salario anual del empleado 1 es: " + em1.getSalario() * 12);
        double nuevoSal = em1.getSalario()*1.1;
        em1.setSalario(nuevoSal);
        System.out.println("El salario anual del empleado 2 es: " + em2.getSalario() * 12);
        em2.setSalario(em2.getSalario() * 1.1);

        System.out.println("\n***** Salarios Anuales con aumento del 10% *****");
        System.out.println("El salario anual del empleado 1 con aumento es: " + em1.getSalario() * 12);
        System.out.println("El salario anual del empleado 2 con aumento es: " + em2.getSalario() * 12);

        sc.close();
    }
}

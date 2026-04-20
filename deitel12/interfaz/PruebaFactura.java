package deitel12.interfaz;

import deitel12.negocio.Factura;
import java.util.Scanner;

public class PruebaFactura {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el numero de la pieza: ");
        String numeroPieza = scanner.nextLine();

        System.out.println("Ingrese la descripción de la pieza: ");
        String descripcion = scanner.nextLine();

        System.out.println("Ingrese la cantidad: ");
        int cantidad = Integer.parseInt(scanner.nextLine());
        if (cantidad <= 0 )
            System.out.println("La cantidad no puede ser negativa.");

        System.out.println("Ingrese el precio por artículo: ");
        double precio = Double.parseDouble(scanner.nextLine());
        if (precio <= 0)
            System.out.println("El precio del artículo no puede ser negativo");

        Factura factura = new Factura(numeroPieza,descripcion,cantidad,precio);
        System.out.println("    Factura     ");
        System.out.println(factura);
    }
}
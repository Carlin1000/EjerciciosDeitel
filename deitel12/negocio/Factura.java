package deitel12.negocio;

public class Factura {
    private String numeroPieza;
    private String descripcionPieza;
    private int cantidad;
    private double precioPorArticulo;

    public Factura(String numeroPieza, String descripcionPieza, int cantidad,
                   double precioPorArticulo){
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        setCantidad(cantidad);
        setPrecioPorArticulo(precioPorArticulo);
    }

    public String getNumeroPieza() {
        return numeroPieza;
    }

    public void setNumeroPieza(String numeroPieza) {
        this.numeroPieza = numeroPieza;
    }

    public String getDescripcionPieza() {
        return descripcionPieza;
    }

    public void setDescripcionPieza(String descripcionPieza) {
        this.descripcionPieza = descripcionPieza;
    }

    public int getCantidad() {
        return cantidad;
    }

    public boolean setCantidad(int cantidad){
        if (cantidad > 0){
            this.cantidad = cantidad;
            return true;
        }else{
            this.cantidad = 0;
        }
        return false;
    }

    public double getPrecioPorArticulo() {
        return precioPorArticulo;
    }

    public boolean setPrecioPorArticulo(double precio){
        if (precio > 0){
            this.precioPorArticulo = precio;
            return true;
        }else{
            this.precioPorArticulo = 0;
        }
        return false;
    }

    public double obtenerMontoFactura(){
        return cantidad*precioPorArticulo;
    }

    @Override
    public String toString(){
        return "Numero de pieza: "+numeroPieza+
                "\nDescripción de la Pieza: "+descripcionPieza+
                "\nCantidad: "+cantidad+
                "\nPrecio por Artículo: $"+precioPorArticulo+
                "\nMonto total: $"+obtenerMontoFactura();
    }
}
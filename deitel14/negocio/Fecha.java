package deitel14.negocio;

public class Fecha {
    private int mes;
    private int dia;
    private int anio;

    public Fecha(int mes, int dia, int anio) {
        setMes(mes);
        setDia(dia);
        setAnio(anio);
    }

    public int getMes() {
        return mes;
    }

    public boolean setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
            return true;
        }
        this.mes = 1;
        return false;
    }

    public int getDia() {
        return dia;
    }

    public boolean setDia(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.dia = dia;
            return true;
        }
        this.dia = 1;
        return false;
    }

    public int getAnio() {
        return anio;
    }

    public boolean setAnio(int anio) {
        if (anio > 0) {
            this.anio = anio;
            return true;
        }
        this.anio = 1;
        return false;
    }

    public String mostrarFecha() {
        return mes + "/" + dia + "/" + anio;
    }

    @Override
    public String toString() {
        return "Fecha: " + mostrarFecha();
    }
}
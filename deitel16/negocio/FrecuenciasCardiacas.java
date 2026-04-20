package deitel16.negocio;

public class FrecuenciasCardiacas {
    private String nombre;
    private String apellido;
    private int mesNacimiento;
    private int diaNacimiento;
    private int anioNacimiento;

    public FrecuenciasCardiacas(String nombre, String apellido, int mesNacimiento, int diaNacimiento, int anioNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        setMesNacimiento(mesNacimiento);
        setDiaNacimiento(diaNacimiento);
        setAnioNacimiento(anioNacimiento);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getMesNacimiento() { return mesNacimiento; }
    public boolean setMesNacimiento(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mesNacimiento = mes;
            return true;
        }
        this.mesNacimiento = 1;
        return false;
    }

    public int getDiaNacimiento() { return diaNacimiento; }
    public boolean setDiaNacimiento(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.diaNacimiento = dia;
            return true;
        }
        this.diaNacimiento = 1;
        return false;
    }

    public int getAnioNacimiento() { return anioNacimiento; }
    public boolean setAnioNacimiento(int anio) {
        if (anio > 0) {
            this.anioNacimiento = anio;
            return true;
        }
        this.anioNacimiento = 1;
        return false;
    }

    public int calcularEdad(int anioActual) {
        return anioActual - anioNacimiento;
    }

    public int calcularFrecuenciaMaxima(int anioActual) {
        return 220 - calcularEdad(anioActual);
    }

    public String calcularFrecuenciaEsperada(int anioActual) {
        int max = calcularFrecuenciaMaxima(anioActual);
        int minEsperado = (int)(max * 0.50);
        int maxEsperado = (int)(max * 0.85);
        return minEsperado + " - " + maxEsperado + " ppm";
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + apellido +
                "\nFecha de nacimiento: " + diaNacimiento + "/" + mesNacimiento + "/" + anioNacimiento;
    }
}
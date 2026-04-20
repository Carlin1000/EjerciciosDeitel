package deitel17.negocio;

public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int fechaNacimiento;
    private double altura;
    private double peso;

    public PerfilMedico(String nombre, String apellido, String sexo, int diaNacimiento, int mesNacimiento,
                        int fechaNacimiento, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        setDiaNacimiento(diaNacimiento);
        setMesNacimiento(mesNacimiento);
        setfechaNacimiento(fechaNacimiento);
        setAltura(altura);
        setPeso(peso);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public int getDiaNacimiento() { return diaNacimiento; }
    public boolean setDiaNacimiento(int dia) {
        if (dia >= 1 && dia <= 31) {
            this.diaNacimiento = dia;
            return true;
        }
        this.diaNacimiento = 1;
        return false;
    }

    public int getMesNacimiento() { return mesNacimiento; }
    public boolean setMesNacimiento(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mesNacimiento = mes;
            return true;
        }
        this.mesNacimiento = 1;
        return false;
    }

    public int getfechaNacimiento() { return fechaNacimiento; }
    public boolean setfechaNacimiento(int anio) {
        if (anio > 0) {
            this.fechaNacimiento = anio;
            return true;
        }
        this.fechaNacimiento = 1;
        return false;
    }

    public double getAltura() { return altura; }
    public boolean setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
            return true;
        }
        this.altura = 0;
        return false;
    }

    public double getPeso() { return peso; }
    public boolean setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
            return true;
        }
        this.peso = 0;
        return false;
    }

    public int calcularEdad(int fechaActual) {
        return fechaActual - fechaNacimiento;
    }

    public int calcularFrecuenciaMaxima(int fechaActual) {
        return 220 - calcularEdad(fechaActual);
    }

    public String calcularFrecuenciaEsperada(int fechaActual) {
        int max = calcularFrecuenciaMaxima(fechaActual);
        int minEsperado = (int)(max * 0.50);
        int maxEsperado = (int)(max * 0.85);
        return minEsperado + " - " + maxEsperado + " ppm";
    }

    public double calcularBMI() {
        double alturaMetros = altura / 100;
        return peso / (alturaMetros * alturaMetros);
    }

    public String clasificarBMI() {
        double bmi = calcularBMI();
        if (bmi < 18.5) {
            return "Bajo peso";
        } else if (bmi <= 24.9) {
            return "Normal";
        } else if (bmi <= 29.9) {
            return "Sobrepeso";
        } else {
            return "Obeso";
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + apellido +
                "\nSexo: " + sexo +
                "\nFecha de nacimiento: " + diaNacimiento + "/" + mesNacimiento + "/" + fechaNacimiento +
                "\nAltura: " + altura + " cm" +
                "\nPeso: " + peso + " kg";
    }
}
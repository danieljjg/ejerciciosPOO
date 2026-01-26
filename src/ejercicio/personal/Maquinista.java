package ejercicio.personal;

import java.util.Objects;

public class Maquinista {

    private String nombreCompleto;
    private String dni;
    private double sueldoMensualBruto;
    private String rango;

    public Maquinista() {}

    public Maquinista(String dni) {
        this.dni = dni;
    }

    public Maquinista(String nombreCompleto,  String dni, double sueldoMensualBruto, String rango) {
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.sueldoMensualBruto = sueldoMensualBruto;
        this.rango = rango;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public double getSueldoMensual() {
        return sueldoMensualBruto;
    }

    public void setSueldoMensual(double sueldoMensualBruto) {
        this.sueldoMensualBruto = sueldoMensualBruto;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public static void sueldoNeto(double sueldo) {
        System.out.println("Tu sueldo neto es : " + (sueldo * 0.3215));
    }

    public void mostrarNombreMayusculas() {
        this.nombreCompleto.toUpperCase();
    }

    @Override
    public String toString() {
        return
                "nombreCompleto='" + nombreCompleto + '\'' +
                ", dni='" + dni + '\'' +
                ", sueldoMensual=" + sueldoMensualBruto +
                ", rango='" + rango;
    }

    @Override
    public boolean equals(Object obj) {

        if(obj == null || getClass() != obj.getClass()) return false;

        Maquinista that = (Maquinista) obj;

        return Objects.equals(this.dni, that.getDni());

    }
}

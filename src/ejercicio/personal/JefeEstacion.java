package ejercicio.personal;

import java.util.Objects;

public class JefeEstacion {

    private String nombreCompleto;
    private String dni;

    public JefeEstacion(){}

    public JefeEstacion(String nombreCompleto, String dni) {
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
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

    public String nombreMayusculas() {
        return this.nombreCompleto.toUpperCase();
    }

    public static void mostrarEstadoDeAnimo() {
        System.out.println("Estoy muy feliz");
    }

    @Override
    public String toString() {
        return
                "nombreCompleto='" + nombreCompleto + '\'' +
                        ", dni='" + dni;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        JefeEstacion that = (JefeEstacion) o;
        return Objects.equals(dni, that.dni);
    }


}

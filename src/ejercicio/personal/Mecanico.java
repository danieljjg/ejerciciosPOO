package ejercicio.personal;

import java.util.Objects;
import java.util.Random;

public class Mecanico {

    private String nombreCompleto;
    private String telefono;
    public static String[] especalidades = {"chapista", "pintor", "mantenimiento", "reparación", "recambista"};
    private String especialidad;
    private JefeEstacion jefeEstacion;

    public Mecanico(){
        this.especialidad = elegirEspecialidad();
    }

    public Mecanico(String nombreCompleto, String telefono, JefeEstacion jefeEstacion) {
        this();
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.jefeEstacion = jefeEstacion;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public JefeEstacion getJefeEstacion() {
        return jefeEstacion;
    }

    public void setJefeEstacion(JefeEstacion jefeEstacion) {
        this.jefeEstacion = jefeEstacion;
    }


    private static String elegirEspecialidad() {
        Random r = new Random();
        return especalidades[r.nextInt(especalidades.length)];
    }

    public void decirEspecialidad() {
        System.out.println("Soy " + this.especialidad);
    }

    @Override
    public String toString() {
        return
                "nombreCompleto='" + nombreCompleto + '\'' +
                ", telefono='" + telefono + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", jefeEstacion=" + jefeEstacion;
    }

    @Override
    public boolean equals(Object o) {

        if (o == null || getClass() != o.getClass()) return false;

        Mecanico mecanico = (Mecanico) o;

        return Objects.equals(nombreCompleto, mecanico.nombreCompleto) && Objects.equals(telefono, mecanico.telefono) && Objects.equals(especialidad, mecanico.especialidad) && Objects.equals(jefeEstacion, mecanico.jefeEstacion);

    }


}

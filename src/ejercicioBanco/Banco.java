package ejercicioBanco;

public class Banco {
    private double capital;
    private final String nombre;
    private String direccionCentral;

    public Banco(String nombre) {
        this.nombre = nombre;
        this.capital = 5.2;
    }

    public String getDireccionCentral() {
        return direccionCentral;
    }

    public void setDireccionCentral(String direccionCentral) {
        this.direccionCentral = direccionCentral;
    }

    public String getNombre() {
        return nombre;
    }



    public double getCapital() {
        return capital;
    }

    public void setCapital(double capital) {
        this.capital = capital;
    }

    @Override
    public String toString() {
        return "Banco{" +
                "capital=" + capital +
                ", nombre='" + nombre + '\'' +
                ", direccionCentral='" + direccionCentral + '\'' +
                '}';
    }
}

package ejercicio.maquinaria;

import java.util.Objects;
import java.util.Random;

public class Vagon {

    public static final int CAPACIDAD_KILOS = 100000;
    private int capacidadActual;
    public static final String[] mercancias = {"comida", "juguetes", "animales", "personas", "material"};
    private String mercancia;

    public Vagon(){}

    public Vagon(int capacidadActual) {
        this.capacidadActual = capacidadActual;
        this.mercancia = elegirMercancia();
    }

    public int getCapacidadActual() {
        return capacidadActual;
    }

    public void setCapacidadActual(int capacidadActual) {
        this.capacidadActual = capacidadActual;
    }

    public String getMercancia() {
        return mercancia;
    }

    public void setMercancia(String mercancia) {
        this.mercancia = mercancia;
    }

    private static String elegirMercancia() {
        Random r = new Random();
        return mercancias[r.nextInt(mercancias.length)];
    }

    public int calcularEspacioLibre() {
        return this.capacidadActual - CAPACIDAD_KILOS;
    }


    @Override
    public String toString() {
        return
                "capacidadActual=" + capacidadActual +
                ", mercancia='" + mercancia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vagon vagon = (Vagon) o;
        return capacidadActual == vagon.capacidadActual && Objects.equals(mercancia, vagon.mercancia);
    }


}

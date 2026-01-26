package ejercicio.maquinaria;

import ejercicio.personal.Maquinista;

import java.util.Arrays;
import java.util.Objects;

public class Tren {

    private Locomotora locomotora;
    private Vagon[] vagones = new  Vagon[5];
    private int vagonesActuales = 0;
    private Maquinista maquinista;

    public Tren(){}

    public Tren(Locomotora locomotora, Maquinista maquinista){
        this.locomotora = locomotora;
        this.maquinista = maquinista;
    }

    public Locomotora getLocomotora() {
        return locomotora;
    }

    public void setLocomotora(Locomotora locomotora) {
        this.locomotora = locomotora;
    }

    public Vagon[] getVagones() {
        return vagones;
    }

    public void setVagones(Vagon[] vagones) {
        this.vagones = vagones;
    }

    public Maquinista getMaquinista() {
        return maquinista;
    }

    public void setMaquinista(Maquinista maquinista) {
        this.maquinista = maquinista;
    }

    public void addVagon() {
        if(vagonesActuales < vagones.length) {
            vagones[vagonesActuales] = new Vagon();
            vagonesActuales++;
        } else {
            System.out.println("No se pueden añadir mas vagones");
        }
    }

    @Override
    public String toString() {
        return
                "locomotora=" + locomotora +
                ", vagones=" + Arrays.toString(vagones) +
                ", maquinista=";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tren tren = (Tren) o;
        return Objects.equals(locomotora, tren.locomotora) && Objects.deepEquals(vagones, tren.vagones) && Objects.equals(maquinista, tren.maquinista);
    }


}

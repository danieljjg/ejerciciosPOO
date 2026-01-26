package ejercicio.maquinaria;

import ejercicio.personal.Mecanico;

import java.time.LocalDateTime;
import java.util.Objects;

public class Locomotora {

    private String matricula;
    private int potenciaMotor;
    private LocalDateTime antiguedad;
    private Mecanico mecanico;

    public Locomotora(){}

    public Locomotora(String matricula, int potenciaMotor, LocalDateTime antiguedad, Mecanico mecanico) {
        this.matricula = matricula;
        this.potenciaMotor = potenciaMotor;
        this.antiguedad = antiguedad;
        this.mecanico = mecanico;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getPotenciaMotor() {
        return potenciaMotor;
    }

    public void setPotenciaMotor(int potenciaMotor) {
        this.potenciaMotor = potenciaMotor;
    }

    public LocalDateTime getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(LocalDateTime antiguedad) {
        this.antiguedad = antiguedad;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
    }

    @Override
    public String toString() {
        return
                "matricula='" + matricula + '\'' +
                ", potenciaMotor=" + potenciaMotor +
                ", antiguedad=" + antiguedad +
                ", mecanico=" + mecanico;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Locomotora that = (Locomotora) o;
        return potenciaMotor == that.potenciaMotor && Objects.equals(matricula, that.matricula) && Objects.equals(antiguedad, that.antiguedad) && Objects.equals(mecanico, that.mecanico);
    }


}

package ejercicioBanco;

import java.util.Objects;

public class CuentaCorriente {

    private String nombre;
    private String dni;
    private double saldo = 0;
    private double limiteDescubierto;
    private Banco banco;

    public CuentaCorriente() {

    }

    public CuentaCorriente(double saldo) {
        this.saldo = saldo;
        limiteDescubierto = 0;
    }

    public CuentaCorriente(String nombre, String dni) {
        this.nombre = nombre;
        limiteDescubierto = -50;

        if(comprobarDni(dni)) {
            this.dni = dni;
        } else {
            dni = "";
        }
    }

    public CuentaCorriente(double saldo, double limiteDescubierto, String dni) {
        this.saldo = saldo;
        this.limiteDescubierto = limiteDescubierto;

        if(comprobarDni(dni)) {
            this.dni = dni;
        } else {
            dni = "";
        }

    }

    public CuentaCorriente(String dni, double saldo, double limiteDescubierto, Banco banco) {
        this.dni = dni;
        this.saldo = saldo;
        this.limiteDescubierto = limiteDescubierto;
        this.banco = banco;
    }

    public Banco getBanco() {
        return banco;
    }

    public void setBanco(Banco banco) {
        this.banco = banco;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if(comprobarDni(dni)) {
            this.dni = dni;
        } else {
            dni = "";
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteDescubierto() {
        return limiteDescubierto;
    }

    public void setLimiteDescubierto(double limiteDescubierto) {
        this.limiteDescubierto = limiteDescubierto;
    }

    public void ingresar(double cantidad){
        this.saldo += cantidad;
    }

    public boolean retirar(double cantidad){

        if(this.saldo - cantidad < limiteDescubierto) {
            return false;
        }

        this.saldo -= cantidad;
        return true;

    }


    private boolean comprobarDni(String dni) {
        String regex = "^\\d{8}[A-Z]$";
        return dni.matches(regex) ? true : false;
    }

    @Override
    public String toString() {
        return
                "nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", saldo=" + saldo +
                ", limiteDescubierto=" + limiteDescubierto +
                ", banco=" + banco;
    }

    @Override
    public boolean equals(Object o) {

        // Si el objeto es nulo o la clase del objeto es distinta a en la que estamos. Que me devuelva false.
        if (o == null || getClass() != o.getClass()) return false;

        // Hago un casting. Object o lo paso a CuentaCorriente.
        CuentaCorriente that = (CuentaCorriente) o;

        // Compruebo si el dni del propio objeto es igual al dni pasado como parámetro.
        return Objects.equals(dni, that.dni);

    }

}

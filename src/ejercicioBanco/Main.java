package ejercicioBanco;


public class Main {

    public static void main(String[] args) {

        CuentaCorriente c1 = new CuentaCorriente(500, -100, "03217067K");

        CuentaCorriente c2 = new CuentaCorriente(500);

        System.out.println("Son las dos cuentas corrientes equivalentes ???");

        System.out.println(c1.equals(null));

        Banco b = new Banco("Caixa");


        CuentaCorriente c3 = new CuentaCorriente("ASDFGHJK9", 700, 0, b);

        System.out.println(c3);

        c3.setBanco(new Banco("Santander"));

        System.out.println(c3);



    }


}

package ejercicio;

import ejercicio.maquinaria.Locomotora;
import ejercicio.maquinaria.Tren;
import ejercicio.maquinaria.Vagon;
import ejercicio.personal.JefeEstacion;
import ejercicio.personal.Maquinista;
import ejercicio.personal.Mecanico;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class Main {

    static Scanner sc = new  Scanner(System.in);
    static List<Mecanico> mecanicos = new ArrayList<>();
    static List<Maquinista> maquinistas = new ArrayList<>();
    static List<JefeEstacion> jefesEstacion = new ArrayList<>();
    static List<Tren> trenes = new ArrayList<>();
    static List<Vagon> vagones = new ArrayList<>();
    static List<Locomotora> locomotoras = new ArrayList<>();
    static Random r = new Random();

    public static void main(String[] args) {

        sc.useDelimiter("\n");
        JefeEstacion jefe = new JefeEstacion();
        jefesEstacion.add(jefe);


        int opcion;



        do{

            System.out.println("1. Gestionar Mecanicos");
            System.out.println("2. Gestionar Maquinistas");
            System.out.println("3. Gestionar Jefes de estacion");
            System.out.println("4. Gestionar Trenes");
            System.out.println("5. Gestionar Vagones");
            System.out.println("6. Gestionar Locomotoras");

            System.out.println("Introduce una opción ");
            opcion = sc.nextInt();

            switch (opcion){

                case 1 -> gestionarMecanicos(mecanicos);
                case 2 -> gestionarMaquinistas(maquinistas);
                case 3 -> gestionarJefesEstacion(jefesEstacion);
                case 4 -> gestionarTrenes(trenes);
                case 5 -> gestionarLocomotoras(locomotoras);
                case 6 -> gestionarVagones(vagones);

            }

            if(opcion==0){
                break;
            }

        }while(true);
    }


    private static void gestionarMecanicos(List<Mecanico> mecanicos) {
        System.out.println("Crear Mecanico");

        String nombre;
        String telefono;
        JefeEstacion jefeEstacion;
        {

            for (int i = 0; i < 5; i++) {

                System.out.println("Introduce el nombre");
                nombre = sc.next();
                System.out.println("Introduce el telefono");
                telefono = sc.next();
                System.out.println("Introduce el jefe de estacion");
                jefeEstacion = jefesEstacion.get(r.nextInt(jefesEstacion.size()));

                Mecanico m = new Mecanico(nombre, telefono, jefeEstacion);

                mecanicos.add(m);

            }

            for(int i = 0; i < mecanicos.size(); i++){
                System.out.println(mecanicos.get(i));
            }

            // TIPO DE DATO - Variable que se va a utilizar dentro del bucle - Nombre de la lista
            for(Mecanico mecanico : mecanicos) {
                System.out.println(mecanico);
            }

            mecanicos.remove(0);
            Mecanico m = mecanicos.get(5);
            mecanicos.remove(m);

        }

    }
    private static void gestionarMaquinistas(List<Maquinista> maquinisitas) {

    }
    private static void gestionarJefesEstacion(List<JefeEstacion> jefes) {

    }
    private static void gestionarTrenes(List<Tren> trenes) {

    }
    private static void gestionarVagones(List<Vagon> vagones) {

    }
    private static void gestionarLocomotoras(List<Locomotora> locomotoras) {

    }

}

package co.edu.uniquindio.universidad.abstractfactory.main;

import java.util.Scanner;
import co.edu.uniquindio.universidad.abstractfactory.fabrica.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        fabricar fabrica;

        System.out.println("Seleccione Proceso:");
        System.out.println("1. Humanos");
        System.out.println("2. Aliens");

        int opcion = sc.nextInt();

        if (opcion == 1) {
            fabrica = new FabricaHumano();
        } else if (opcion == 2) {
            fabrica = new FabricaAlien();
        }else {
            System.out.println("Opción inválida");
            return;
        }
        Juego juego = new Juego(fabrica);
        juego.iniciarBatalla();
    }
}

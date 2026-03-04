package co.edu.uniquindio.universidad.factorymethod.main;

import java.util.Scanner;
import co.edu.uniquindio.universidad.factorymethod.creador.GeneradorNivel;
import co.edu.uniquindio.universidad.factorymethod.creador.NivelBosque;
import co.edu.uniquindio.universidad.factorymethod.creador.NivelCementerio;

public class Juego {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GeneradorNivel nivel;

        System.out.println("Seleccione el nivel");
        System.out.println("1. Bosque");
        System.out.println("2. Cementerio");

        int opcion = sc.nextInt();

        if (opcion == 1) {
            nivel = new NivelBosque();
        } else if (opcion == 2) {
            nivel = new NivelCementerio();
        } else {
            System.out.println("Opción inválida");
            return;
        }
        nivel.spawn();
    }
}
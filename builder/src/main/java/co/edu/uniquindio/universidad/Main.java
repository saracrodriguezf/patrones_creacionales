package co.edu.uniquindio.universidad;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Director director = new Director();
        HeroBuilder builder = new HeroBuilder();

        int opcion;

        do {
            System.out.println("===== MENU BUILDER =====");
            System.out.println("1. Crear Guerrero");
            System.out.println("2. Crear Mago");
            System.out.println("3. Crear Arquero");
            System.out.println("4. Crear Personaje Personalizado");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    director.construirGuerrero(builder);
                    System.out.println(builder.getResult());
                    break;

                case 2:
                    director.construirMago(builder);
                    System.out.println(builder.getResult());
                    break;

                case 3:
                    director.construirArquero(builder);
                    System.out.println(builder.getResult());
                    break;

                case 4:
                    builder.reset();

                    System.out.print("Ingrese clase: ");
                    builder.setClase(scanner.nextLine());

                    System.out.print("Ingrese arma: ");
                    builder.setArma(scanner.nextLine());

                    System.out.print("Ingrese habilidad: ");
                    builder.setHabilidad(scanner.nextLine());

                    System.out.println(builder.getResult());
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}
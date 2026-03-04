package co.edu.uniquindio.universidad.prototype;
public class Main {

    public static void main(String[] args) {

        GestorPrototipos gestor = new GestorPrototipos();

        // Crear prototipos base
        Zombie zombieBase = new Zombie(100, 15);
        ZombieEspecial zombieEspecialBase = new ZombieEspecial(200, 30, true);

        // Registrar prototipos
        gestor.anadir("zombie", zombieBase);
        gestor.anadir("zombieEspecial", zombieEspecialBase);

        // Clonar enemigos
        Enemigo enemigo1 = gestor.obtener("zombie");
        Enemigo enemigo2 = gestor.obtener("zombieEspecial");

        // Mostrar resultados
        enemigo1.mostrar();
        enemigo2.mostrar();
    }
}
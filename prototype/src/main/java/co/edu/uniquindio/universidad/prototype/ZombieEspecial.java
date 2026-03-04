package co.edu.uniquindio.universidad.prototype;

public class ZombieEspecial extends Zombie {

    private boolean armadura;

    public ZombieEspecial(int vida, int dano, boolean armadura) {
        super(vida, dano);
        this.armadura = armadura;
    }

    // Constructor copia
    public ZombieEspecial(ZombieEspecial otro) {
        super(otro);
        this.armadura = otro.armadura;
    }

    @Override
    public Enemigo clonar() {
        return new ZombieEspecial(this);
    }

    @Override
    public void mostrar() {
        System.out.println("Zombie Especial -> Vida: " + vida +
                " | Daño: " + dano +
                " | Armadura: " + armadura);
    }
}
package co.edu.uniquindio.universidad.prototype;

public class Zombie implements Enemigo {

    protected int vida;
    protected int dano;

    public Zombie(int vida, int dano) {
        this.vida = vida;
        this.dano = dano;
    }

    // Constructor copia (para clonar)
    public Zombie(Zombie otro) {
        this.vida = otro.vida;
        this.dano = otro.dano;
    }

    @Override
    public Enemigo clonar() {
        return new Zombie(this);
    }

    @Override
    public void mostrar() {
        System.out.println("Zombie -> Vida: " + vida + " | Daño: " + dano);
    }
}
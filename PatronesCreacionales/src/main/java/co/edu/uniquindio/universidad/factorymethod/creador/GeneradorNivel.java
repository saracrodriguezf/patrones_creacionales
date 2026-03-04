package co.edu.uniquindio.universidad.factorymethod.creador;

import co.edu.uniquindio.universidad.factorymethod.producto.Enemigo;

public abstract class GeneradorNivel {
    public abstract Enemigo crearEnemigo();
    public void spawn(){
        Enemigo enemigo = crearEnemigo();
        enemigo.atacar();
    }
}

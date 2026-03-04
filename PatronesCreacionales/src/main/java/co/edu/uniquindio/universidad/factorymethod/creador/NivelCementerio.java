package co.edu.uniquindio.universidad.factorymethod.creador;

import co.edu.uniquindio.universidad.factorymethod.producto.Enemigo;
import co.edu.uniquindio.universidad.factorymethod.producto.Zombie;

public class NivelCementerio extends GeneradorNivel{
    public Enemigo crearEnemigo(){
        return new Zombie();
    }
}

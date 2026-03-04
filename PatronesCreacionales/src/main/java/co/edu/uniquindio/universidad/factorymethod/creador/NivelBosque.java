package co.edu.uniquindio.universidad.factorymethod.creador;

import co.edu.uniquindio.universidad.factorymethod.producto.Enemigo;
import co.edu.uniquindio.universidad.factorymethod.producto.Arquero;

public class NivelBosque extends GeneradorNivel{
    public Enemigo crearEnemigo(){
       return new Arquero();
    }
}

package co.edu.uniquindio.universidad.abstractfactory.main;

import co.edu.uniquindio.universidad.abstractfactory.fabrica.fabricar;
import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Guerrero;
import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Vehiculo;

public class Juego {
    private Guerrero guerrero;
    private Vehiculo vehiculo;

    public Juego(fabricar fabrica){
        guerrero = fabrica.crearGuerrero();
        vehiculo = fabrica.crearVehiculo();
    }
    public void iniciarBatalla(){
        guerrero.atacar();
        vehiculo.mover();
    }
}

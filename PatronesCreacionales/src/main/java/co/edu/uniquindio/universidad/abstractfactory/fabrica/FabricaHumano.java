package co.edu.uniquindio.universidad.abstractfactory.fabrica;

import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Vehiculo;
import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Guerrero;
import co.edu.uniquindio.universidad.abstractfactory.fabricahumana.SoldadoRifle;
import co.edu.uniquindio.universidad.abstractfactory.fabricahumana.TanqueMilitar;

public class FabricaHumano implements fabricar {
    public Guerrero crearGuerrero(){
        return new SoldadoRifle();
    }
    public Vehiculo crearVehiculo(){
        return new TanqueMilitar();
    }
}

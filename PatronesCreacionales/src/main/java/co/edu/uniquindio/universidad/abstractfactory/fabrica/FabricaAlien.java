package co.edu.uniquindio.universidad.abstractfactory.fabrica;

import co.edu.uniquindio.universidad.abstractfactory.fabricaalien.GuerreroPlasma;
import co.edu.uniquindio.universidad.abstractfactory.fabricaalien.NaveFlotante;
import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Vehiculo;
import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Guerrero;

public class FabricaAlien implements fabricar {
    public Guerrero crearGuerrero(){
        return new GuerreroPlasma();
    }
    public Vehiculo crearVehiculo(){
        return new NaveFlotante();
    }

}

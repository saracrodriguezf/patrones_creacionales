package co.edu.uniquindio.universidad.abstractfactory.fabrica;

import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Guerrero;
import co.edu.uniquindio.universidad.abstractfactory.guerreroyvehiculo.Vehiculo;

public interface fabricar {
    Guerrero crearGuerrero();
    Vehiculo crearVehiculo();
}

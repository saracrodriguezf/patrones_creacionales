package co.edu.uniquindio.universidad.prototype;

import java.util.HashMap;
import java.util.Map;

public class GestorPrototipos {

    private Map<String, Enemigo> prototipos = new HashMap<>();

    public void anadir(String nombre, Enemigo prototipo) {
        prototipos.put(nombre, prototipo);
    }

    public Enemigo obtener(String nombre) {
        Enemigo prototipo = prototipos.get(nombre);
        if (prototipo != null) {
            return prototipo.clonar();
        }
        return null;
    }
}
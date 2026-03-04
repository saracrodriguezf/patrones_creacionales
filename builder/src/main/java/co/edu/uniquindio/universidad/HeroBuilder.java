package co.edu.uniquindio.universidad;

public class HeroBuilder implements IBuilderPersonaje {

    private Personaje personaje;

    public HeroBuilder() {
        reset();
    }

    @Override
    public void reset() {
        personaje = new Personaje();
    }

    @Override
    public void setClase(String clase) {
        personaje.setClase(clase);
    }

    @Override
    public void setArma(String arma) {
        personaje.setArma(arma);
    }

    @Override
    public void setHabilidad(String habilidad) {
        personaje.setHabilidad(habilidad);
    }

    @Override
    public Personaje getResult() {
        return personaje;
    }
}
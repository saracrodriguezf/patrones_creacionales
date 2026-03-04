package co.edu.uniquindio.universidad;

public interface IBuilderPersonaje {

    void reset();
    void setClase(String clase);
    void setArma(String arma);
    void setHabilidad(String habilidad);
    Personaje getResult();
}
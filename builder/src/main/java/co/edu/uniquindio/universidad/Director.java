package co.edu.uniquindio.universidad;

public class Director {

    public void construirGuerrero(IBuilderPersonaje builder) {
        builder.reset();
        builder.setClase("Guerrero");
        builder.setArma("Espada");
        builder.setHabilidad("Fuerza bruta");
    }

    public void construirMago(IBuilderPersonaje builder) {
        builder.reset();
        builder.setClase("Mago");
        builder.setArma("Bastón");
        builder.setHabilidad("Magia elemental");
    }

    public void construirArquero(IBuilderPersonaje builder) {
        builder.reset();
        builder.setClase("Arquero");
        builder.setArma("Arco");
        builder.setHabilidad("Disparo preciso");
    }
}
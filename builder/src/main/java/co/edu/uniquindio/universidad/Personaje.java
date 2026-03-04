package co.edu.uniquindio.universidad;

public class Personaje {

    private String clase;
    private String arma;
    private String habilidad;

    public void setClase(String clase) {
        this.clase = clase;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }

    @Override
    public String toString() {
        return "Personaje {" +
                "clase='" + clase + '\'' +
                ", arma='" + arma + '\'' +
                ", habilidad='" + habilidad + '\'' +
                '}';
    }
}
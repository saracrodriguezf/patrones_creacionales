package co.edu.uniquindio.universidad.singleton;

public class Juego {
    public static void main(String[] args) {

        GestorJuego juego1 = GestorJuego.obtenerInstancia();

        juego1.iniciarJuego();
        juego1.aumentarPuntaje(100);
        juego1.cambiarNivel();

        GestorJuego juego2 = GestorJuego.obtenerInstancia();

        juego2.aumentarPuntaje(50);
    }

}

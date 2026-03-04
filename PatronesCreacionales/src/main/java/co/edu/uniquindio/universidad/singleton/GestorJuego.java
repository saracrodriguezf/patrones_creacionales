package co.edu.uniquindio.universidad.singleton;

public class GestorJuego {
        private static GestorJuego instancia;

        private int puntaje;
        private int nivelActual;

        private GestorJuego() {
            puntaje = 0;
            nivelActual = 1;
        }

        public static GestorJuego obtenerInstancia() {

            if (instancia == null) {
                instancia = new GestorJuego();
            }
            return instancia;
        }

        public void iniciarJuego() {
            System.out.println("Juego iniciado");
        }

        public void cambiarNivel() {
            nivelActual++;
            System.out.println("Nivel actual: " + nivelActual);
        }

        public void aumentarPuntaje(int puntos) {
            puntaje += puntos;
            System.out.println("Puntaje: " + puntaje);
        }
}


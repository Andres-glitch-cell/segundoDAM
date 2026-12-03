package repasoColaBloqueante;

import java.util.concurrent.ArrayBlockingQueue;

public class colaBloqueante {
    public static class Repostero extends Thread {
        private final ArrayBlockingQueue<String> transporteGalletas;

        public Repostero(ArrayBlockingQueue<String> transporteGalletas) {
            this.transporteGalletas = transporteGalletas;
        }

        @Override
        public void run() {
            for (int i = 0; i < 6; i++) {
                try {
                    String galletaActual = "Galleta nº" + i + " añadida a la cinta correctamente.";
                    transporteGalletas.put(galletaActual);
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            }
        }
    }

    public static class Empaquetador extends Thread {
        private final ArrayBlockingQueue<String> transporteGalletas;

        public Empaquetador(ArrayBlockingQueue<String> transporteGalletas) {
            this.transporteGalletas = transporteGalletas;
        }

        @Override
        public void run() {
            for (int i = 0; i < 6; i++) {
                try {
                    transporteGalletas.take();
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ArrayBlockingQueue<String> transportadoraGalletas = new ArrayBlockingQueue<>(3);

        Repostero repostero = new Repostero(transportadoraGalletas);
        Empaquetador empaquetador = new Empaquetador(transportadoraGalletas);

        repostero.start();
        empaquetador.start();

        repostero.join();
        empaquetador.join();

    }
}

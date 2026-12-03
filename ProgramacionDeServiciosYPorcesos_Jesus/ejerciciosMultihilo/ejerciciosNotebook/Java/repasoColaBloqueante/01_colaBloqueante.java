package repasoColaBloqueante;

import java.util.concurrent.ArrayBlockingQueue;

class ColaBloqueante {
    public static class Cocinero extends Thread {
        private final ArrayBlockingQueue<String> colaDePlatos;

        public Cocinero(ArrayBlockingQueue<String> colaDePlatos) {
            this.colaDePlatos = colaDePlatos;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                try {
                    String plato = i + "º" + "Plato Entregado.";
                    colaDePlatos.put(plato);
                    System.out.println("Cocinero entrego: " + plato + " a la barra.");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static class Camarero extends Thread {
        private final ArrayBlockingQueue<String> colaDePlatos;

        public Camarero(ArrayBlockingQueue<String> colaDePlatos) {
            this.colaDePlatos = colaDePlatos;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                try {
                    String platoCogidoCamarero = colaDePlatos.take();
                    System.out.println("El camarero sirvió el plato " + platoCogidoCamarero + " al cliente.");
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ArrayBlockingQueue<String> barra = new ArrayBlockingQueue<>(2);

        Cocinero cocinero = new Cocinero(barra);
        Camarero camarero = new Camarero(barra);

        cocinero.start();
        camarero.start();

        cocinero.join();
        camarero.join();

        System.out.println("Platos Entregados Correctamente");
    }
}


// [IMPORTANT]: Entender Código
import java.util.concurrent.ArrayBlockingQueue;

public class ejercicioCinco {

    public static class Productor extends Thread {
        private final ArrayBlockingQueue<Integer> buffer;

        public Productor(ArrayBlockingQueue<Integer> buffer) {
            this.buffer = buffer;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i <= 5; i++) {
                    buffer.put(i);
                    System.out.println("Productor produjo: " + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static class Consumidor extends Thread {
        private final ArrayBlockingQueue<Integer> buffer;

        public Consumidor(ArrayBlockingQueue<Integer> buffer) {
            this.buffer = buffer;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i <= 5; i++) {
                    int producto = buffer.take();
                    System.out.println("Consumidor consumió: " + producto);
                    Thread.sleep(800);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ArrayBlockingQueue<Integer> buffer = new ArrayBlockingQueue<>(3);
        Productor productor = new Productor(buffer);
        Consumidor consumidor = new Consumidor(buffer);

        productor.start();
        consumidor.start();

        productor.join();
        consumidor.join();

        System.out.println("Proceso finalizado con éxito mediante Cola Bloqueante");

    }
}

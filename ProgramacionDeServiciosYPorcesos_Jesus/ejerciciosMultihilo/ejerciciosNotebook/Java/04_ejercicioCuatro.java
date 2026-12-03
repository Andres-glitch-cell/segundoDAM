// [IMPORTANT]: Entender Código
class ejercicioCuatro {
    public static class Almacen {
        private int producto = -1;
        private boolean disponible = false;

        public synchronized void producir(int valor) throws InterruptedException {
            while (disponible) {
                wait();
            }
            this.producto = valor;
            this.disponible = true;
            System.out.println("Producido: " + valor + " cantidad.");
            notifyAll();
        }

        public synchronized int consumir() throws InterruptedException {
            while (!disponible) {
                wait();
            }
            this.disponible = false;
            System.out.println("Se ha consumido: " + producto);
            notifyAll();
            return producto;
        }
    }

    public static class Productor implements Runnable {
        private final Almacen almacen;

        public Productor(Almacen almacen) {
            this.almacen = almacen;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < 5; i++) {
                    almacen.producir(i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static class Consumidor implements Runnable {
        private final Almacen almacen;

        public Consumidor(Almacen almacen) {
            this.almacen = almacen;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < 5; i++) {
                    almacen.consumir();
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Almacen almacen = new Almacen();

        Thread hiloProductor = new Thread(new Productor(almacen), "Productor");
        Thread hiloConsumidor = new Thread(new Consumidor(almacen), "Consumidor");

        hiloProductor.start();
        hiloConsumidor.start();

        hiloProductor.join();
        hiloConsumidor.join();

        System.out.println("Fin del Ejercicio Cuatro");
    }
}

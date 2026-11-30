class ejercicioCuatro {
    public static class Almacen {
        private int producto = -1;
        private boolean disponible = false;

        public synchronized void producir(int valor) {
            while (disponible) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            this.producto = valor;
            this.disponible = true;
            System.out.println("Producido: " + valor + " cantidad.");
            notifyAll();
        }

        public synchronized int consumir() {
            while (!disponible) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            this.disponible = false;
            System.out.println("Se ha consumido: " + producto);
            notifyAll();
            return producto;
        }
    }

    public static class Productor implements Runnable {
        private Almacen almacen;

        public Productor(Almacen almacen) {
            this.almacen = almacen;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                almacen.consumir();
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static class Consumidor implements Runnable {
        private Almacen almacen;

        public Consumidor(Almacen almacen) {
            this.almacen = almacen;
        }

        @Override
        public void run() {

        }
    }

    public static void main(String[] args) {
        Almacen almacen = new Almacen();

        Thread hiloProductor = new Thread(new Productor(almacen), "Productor");
    }
}

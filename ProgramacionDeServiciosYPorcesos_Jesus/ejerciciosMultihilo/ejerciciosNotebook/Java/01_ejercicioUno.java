class ejercicioUno {

    public static class MiHilo extends Thread {
        @Override
        public void run() {
            for (int i = 0; i <= 10; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);

                } catch (InterruptedException e) {
                    System.err.println("Hilo interrumpido");
                }
            }
            System.err.println("Hilo interrumpido");

        }
    }

    public static void main(String[] args) throws InterruptedException {

        MiHilo hilo1 = new MiHilo();
        MiHilo hilo2 = new MiHilo();

        hilo1.start();
        hilo2.start();
        hilo1.join();
        hilo2.join();
        System.out.println("Ambos hilos han terminado");
    }

}

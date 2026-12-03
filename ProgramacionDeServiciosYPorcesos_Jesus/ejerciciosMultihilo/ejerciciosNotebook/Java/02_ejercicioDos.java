public class ejercicioDos {

    public static class HiloUno extends Thread {
        @Override
        public void run() {
            System.out.println("Soy Hilo Uno");
        }
    }

    public static class HiloDos extends Thread {
        @Override
        public void run() {
            System.out.println("Soy Hilo Dos");
        }
    }

    public static class MiTareaRunnable implements Runnable {
        public void run() {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println(Thread.currentThread().getName() + "Iteración: " + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.err.println("Hilo fallido");
            }

        }
    }

    public static void main(String[] args) throws InterruptedException {
        MiTareaRunnable runnableUno = new MiTareaRunnable();
        MiTareaRunnable runnableDos = new MiTareaRunnable();
        Thread hiloRunnableUno = new Thread(runnableUno);
        Thread hiloRunnableDos = new Thread(runnableDos);

        hiloRunnableUno.start();
        hiloRunnableDos.start();
        hiloRunnableUno.join();
        hiloRunnableDos.join();

    }
}

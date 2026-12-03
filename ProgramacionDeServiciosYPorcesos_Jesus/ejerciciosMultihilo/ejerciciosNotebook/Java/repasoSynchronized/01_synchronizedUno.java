package repasocolabloqueawaitnotifysynchr;

public class synchronizedUno {
    public static class Taquilla {
        private int entradas = 10;

        public Taquilla(int entradas) {
            this.entradas = entradas;
        }

        public synchronized void venderEntrada(String nombreCajero) {
            if (entradas > 0) {
                entradas--;
                System.out.println(nombreCajero + " vendió 1 entrada. Quedan: " + entradas);
            } else {
                System.out.println("No quedan entradas");
            }
        }
    }

    public static class Cajero extends Thread {
        private Taquilla taquilla;
        private String nombre;

        public Cajero(Taquilla taquilla, String nombre) {
            this.taquilla = taquilla;
            this.nombre = nombre;
        }

        @Override
        public void run() {
            for (int i = 0; i < 6; i++) {
                taquilla.venderEntrada(nombre);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

    }

    public static void main(String[] args) throws InterruptedException {
        Taquilla taquilla = new Taquilla(10);
        Cajero cajeroUno = new Cajero(taquilla, "Cajero Uno");
        Cajero cajeroDos = new Cajero(taquilla, "Cajero Dos");

        cajeroUno.start();
        cajeroDos.start();

        cajeroUno.join();
        cajeroDos.join();

        System.out.println("Fin de la Jornada de Entradas");
    }

}

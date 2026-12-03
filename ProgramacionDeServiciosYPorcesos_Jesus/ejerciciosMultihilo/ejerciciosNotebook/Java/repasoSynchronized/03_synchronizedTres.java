package repasocolabloqueawaitnotifysynchr;

public class synchronizedTres {

    public static class Impresora {
        private int foliosRestantes = 12;

        public Impresora(int foliosRestantes) {
            this.foliosRestantes = foliosRestantes;
        }

        public synchronized void imprimirHoja(String empleado, int paginas) {
            if (this.foliosRestantes >= paginas) {
                this.foliosRestantes = this.foliosRestantes - paginas;
                System.out.println(
                        empleado + " ha impreso " + paginas + "\nQuedan: " + this.foliosRestantes
                                + " folios.");
            } else {
                System.out.println("ERROR: No hay suficiente papel para " + empleado + " (pidió " + paginas
                        + " páginas, quedan " + this.foliosRestantes + ")");
            }
        }
    }

    public static class Empleado extends Thread {
        private Impresora impresora;
        private String nombre;

        public Empleado(Impresora impresora, String nombre) {
            this.impresora = impresora;
            this.nombre = nombre;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < 3; i++) {
                    impresora.imprimirHoja(nombre, i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Impresora objetoImpresora = new Impresora(12);
        Empleado empleadoUno = new Empleado(objetoImpresora, "Andres");
        Empleado empleadoDos = new Empleado(objetoImpresora, "Aysha");
        Empleado empleadoTres = new Empleado(objetoImpresora, "Persona2");
        Empleado empleadoCuatro = new Empleado(objetoImpresora, "Persona3");

        empleadoUno.start();
        empleadoDos.start();
        empleadoTres.start();
        empleadoCuatro.start();

        empleadoUno.join();
        empleadoDos.join();
        empleadoTres.join();
        empleadoCuatro.join();

        System.out.println("Fin de la jornada de Impresión");
    }
}

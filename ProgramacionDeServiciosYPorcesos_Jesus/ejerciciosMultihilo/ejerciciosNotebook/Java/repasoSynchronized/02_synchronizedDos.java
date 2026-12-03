package repasocolabloqueawaitnotifysynchr;

public class synchronizedDos {

    public static class cuentaBancaria {
        private int saldo = 200;

        public cuentaBancaria(int saldo) {
            this.saldo = saldo;
        }

        public int getSaldo() {
            return saldo;
        }

        public synchronized void ingresarDinero(String persona, int cantidad) {
            this.saldo = this.saldo + cantidad;
            System.out.println(persona + " ha ingresado " + cantidad + " €. Saldo Actual: " + saldo + " €.");
        }

        public synchronized void retirarDinero(String persona, int cantidad) {
            if (saldo >= cantidad) {
                System.out.println("\nTu saldo es de: " + saldo + " €.");
                saldo = saldo - cantidad;
                System.out.println("Tu saldo actual despues del retiro de " + cantidad + " es de: " + saldo + " €.");
            } else {
                System.out.println(
                        persona + " intento retirar " + cantidad + " pero no hay saldo suficiente. (Saldo: " + saldo
                                + " €)");
            }
        }
    }

    public static class Cliente extends Thread {
        private cuentaBancaria cuenta;
        private String nombre;

        public Cliente(cuentaBancaria cuenta, String nombre) {
            this.cuenta = cuenta;
            this.nombre = nombre;
        }

        @Override
        public void run() {
            cuenta.retirarDinero(nombre, 40);
            cuenta.retirarDinero(nombre, 40);
            cuenta.ingresarDinero(nombre, 20);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        cuentaBancaria cuentabancaria = new cuentaBancaria(100);
        Cliente clienteUno = new Cliente(cuentabancaria, "Andrés");
        Cliente clienteDos = new Cliente(cuentabancaria, "Aysha");

        clienteUno.start();
        clienteDos.start();

        clienteUno.join();
        clienteDos.join();
    }
}

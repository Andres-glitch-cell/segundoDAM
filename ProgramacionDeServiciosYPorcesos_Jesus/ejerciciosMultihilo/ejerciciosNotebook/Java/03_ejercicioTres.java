class ejercicioTres {
    public static class Contador {
        private int cuenta = 0;

        public synchronized void incrementar() {
            cuenta++;
        }

        public int getCuenta() {
            return cuenta;
        }
    }

    public static class hiloUno extends Thread {
        private Contador contador;

        public hiloUno(Contador contador) {
            this.contador = contador;
        }

        public Contador getContador() {
            return contador;
        }

        public void setContador(Contador contador) {
            this.contador = contador;
        }

        @Override
        public void run() {
            int contadorHiloUno = 0;
            do {
                contador.incrementar();
                contadorHiloUno++;
            } while (contadorHiloUno < 1000);

            if (contadorHiloUno == 1000) {
                System.out.println("Has llegado a 1000 (Hilo 1)");
            }
        }
    }

    public static class hiloDos extends Thread {
        private Contador contador;

        public hiloDos(Contador contador) {
            this.contador = contador;
        }

        public Contador getContador() {
            return contador;
        }

        public void setContador(Contador contador) {
            this.contador = contador;
        }

        @Override
        public void run() {
            int contadorHiloDos = 0;
            do {
                contador.incrementar();
                contadorHiloDos++;
            } while (contadorHiloDos < 1000);

            if (contadorHiloDos == 1000) {
                System.out.println("Has llegado a 1000 (Hilo 2)");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Contador objetoContador = new Contador();
        hiloUno ejecutarHiloUno = new hiloUno(objetoContador);
        hiloDos ejecutarHiloDos = new hiloDos(objetoContador);

        ejecutarHiloUno.start();
        ejecutarHiloDos.start();
        ejecutarHiloUno.join();
        ejecutarHiloDos.join();

        System.out.println("Este mensaje esta hecho por el main con el getCuenta. \nLa suma total es de: "
                + objetoContador.getCuenta());
    }
}

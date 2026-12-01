package ejercicio1.clases;

public class HiloTaquilla extends Thread {
    private final Taquilla taquilla;

    public HiloTaquilla(Taquilla taquilla) {
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}

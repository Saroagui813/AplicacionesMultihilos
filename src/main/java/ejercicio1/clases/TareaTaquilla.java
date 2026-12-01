package ejercicio1.clases;

public class TareaTaquilla implements Runnable {
    private final Taquilla taquilla;

    public TareaTaquilla(Taquilla taquilla) {
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}

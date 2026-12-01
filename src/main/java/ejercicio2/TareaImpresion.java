package ejercicio2;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class TareaImpresion implements Callable<Justificante> {

    private final Encargo encargo;
    private final AtomicInteger contador;

    public TareaImpresion(Encargo encargo, AtomicInteger contador) {
        if (encargo == null) {
            throw new IllegalArgumentException("El encargo es obligatorio.");
        }
        if (contador == null) {
            throw new IllegalArgumentException("El contador es obligatorio.");
        }
        this.encargo = encargo;
        this.contador = contador;
    }

    @Override
    public Justificante call() throws InterruptedException {
        Thread.sleep(500);

        int importe = encargo.getNumeroFotografias() * encargo.getPrecioFotografia();

        Justificante justificante = new Justificante(encargo.getIdentificador(), importe, Thread.currentThread().getName());

        contador.incrementAndGet();
        return justificante;
    }
}

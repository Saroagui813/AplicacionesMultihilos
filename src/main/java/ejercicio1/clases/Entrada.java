package ejercicio1.clases;

public class Entrada {

    private final int numero;
    private final String nombreCliente;
    private final String taquilla;

    public Entrada(int numero, String nombreCliente, String taquilla) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero debe ser mayor a 0");
        }
        if (nombreCliente == null || nombreCliente.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }
        if (taquilla == null || taquilla.isBlank()) {
            throw new IllegalArgumentException("La taquilla es obligatorio");
        }
        this.numero = numero;
        this.nombreCliente = nombreCliente;
        this.taquilla = taquilla;
    }

    public int getNumero() {
        return numero;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getTaquilla() {
        return taquilla;
    }
}

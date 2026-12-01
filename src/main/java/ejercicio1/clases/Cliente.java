package ejercicio1.clases;

public class Cliente {

    private final String nombre;
    private final int numeroEntradas;

    public Cliente(String nombre, int entradas) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (entradas <= 0) {
            throw new IllegalArgumentException("La entrada debe ser mayor a 0");
        }
        this.nombre = nombre;
        this.numeroEntradas = entradas;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroEntradas() {
        return numeroEntradas;
    }
}

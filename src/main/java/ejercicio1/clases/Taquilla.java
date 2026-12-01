package ejercicio1.clases;

import java.lang.Thread;
import java.util.List;

public class Taquilla {

    private final String nombre;
    private final List<Cliente> cola;
    private final Concierto concierto;

    public Taquilla(String nombre, List<Cliente> cola, Concierto concierto) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (cola == null) {
            throw new IllegalArgumentException("La cola es obligatoria");
        }
        if (concierto == null) {
            throw new IllegalArgumentException("El concierto es obligatorio");
        }
        this.nombre = nombre;
        this.cola = cola;
        this.concierto = concierto;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Cliente> getCola() {
        return cola;
    }

    public Concierto getConcierto() {
        return concierto;
    }

    public void atenderCola() {
        for (Cliente cliente : cola) {
            System.out.println(Thread.currentThread().getName()
                    + " - " + cliente.getNombre()
                    + " - " + cliente.getNumeroEntradas());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Hilo interrumpido: " + e.getMessage());
            }

            List<Entrada> venta = concierto.venderEntradas(cliente, nombre);

            if (venta.isEmpty()) {
                System.out.println(Thread.currentThread().getName()
                        + ": No hay suficientes localidades para " + cliente.getNombre());
            } else {
                StringBuilder numeros = new StringBuilder();
                for (Entrada entrada : venta) {
                    numeros.append(entrada.getNumero()).append(" ");
                }
                System.out.println(Thread.currentThread().getName()
                        + ": venta correcta a " + cliente.getNombre()
                        + " -> entradas " + numeros.toString().trim());
            }
        }
    }
}

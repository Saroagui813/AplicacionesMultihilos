package ejercicio1.clases;

import java.util.ArrayList;
import java.util.List;

public class Concierto {

    private final int aforo;
    private final List<Entrada> entradasVendidas = new ArrayList<>();

    public Concierto(int aforo) {
        if (aforo <= 0) {
            throw new IllegalArgumentException("La aforo debe ser positivo");
        }
        this.aforo = aforo;
    }

    public synchronized List<Entrada> venderEntradas(Cliente cliente, String taquilla) {
        List<Entrada> venta = new ArrayList<>();
        int disponibles = aforo - entradasVendidas.size();
        if (cliente.getNumeroEntradas() <= disponibles) {
            for (int i = 0; i < cliente.getNumeroEntradas(); i++) {
                int numero = entradasVendidas.size() + 1;
                Entrada entrada = new Entrada(numero, cliente.getNombre(), taquilla);
                entradasVendidas.add(entrada);
                venta.add(entrada);
            }
        }
        return venta;
    }

    public synchronized int getAforo() {
        return aforo;
    }

    public synchronized List<Entrada> getEntradasVendidas() {
        return List.copyOf(entradasVendidas);
    }

    public synchronized int getTotalEntradasVendidas() {
        return entradasVendidas.size();
    }

    public synchronized int getEntradasLocalidadesRestantes() {
        return aforo - entradasVendidas.size();
    }
}

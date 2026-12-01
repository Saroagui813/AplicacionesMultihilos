package ejercicio1;

import ejercicio1.clases.*;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) throws InterruptedException {

        Concierto concierto = new Concierto(10);

        List<Cliente> cola1 = new ArrayList<>();
        List<Cliente> cola2 = new ArrayList<>();
        List<Cliente> cola3 = new ArrayList<>();

        cola1.add(new Cliente("Ana", 3));
        cola1.add(new Cliente("Luis", 2));
        cola2.add(new Cliente("Marta", 4));
        cola2.add(new Cliente("Pablo", 1));
        cola3.add(new Cliente("Sara", 2));
        cola3.add(new Cliente("Juan", 3));

        Taquilla t1 = new Taquilla("Taquilla 1", cola1, concierto);
        Taquilla t2 = new Taquilla("Taquilla 2", cola2, concierto);
        Taquilla t3 = new Taquilla("Taquilla 3", cola3, concierto);

        Thread hilo1 = new HiloTaquilla(t1);
        hilo1.setName("Hilo 1");

        Thread hilo2 = new Thread(new TareaTaquilla(t2), "Hilo 2");

        Runnable tarea3 = t3::atenderCola;
        Thread hilo3 = new Thread(tarea3, "Hilo 3");

        hilo1.start();
        hilo2.start();
        hilo3.start();

        hilo1.join();
        hilo2.join();
        hilo3.join();

        System.out.println();
        System.out.println("===== INFORME FINAL =====");
        for (Entrada e : concierto.getEntradasVendidas()) {
            System.out.println("Entrada " + e.getNumero()
                    + " - " + e.getNombreCliente()
                    + " - " + e.getTaquilla());
        }
        System.out.println("Total vendidas: " + concierto.getTotalEntradasVendidas());
        System.out.println("Localidades restantes: " + concierto.getEntradasLocalidadesRestantes());
    }
}

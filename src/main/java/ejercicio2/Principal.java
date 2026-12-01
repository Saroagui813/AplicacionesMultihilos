package ejercicio2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public class Principal {

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger contador = new AtomicInteger(0);

        ExecutorService pool = Executors.newFixedThreadPool(3);

        ScheduledExecutorService informador = Executors.newScheduledThreadPool(1);
        informador.scheduleAtFixedRate(
                () -> System.out.println("[Progreso] Impresiones terminadas: " + contador.get()),
                0, 250, TimeUnit.MILLISECONDS);

        List<Encargo> encargos = List.of(
                new Encargo("E1", 10, 25, 500),
                new Encargo("E2", 5, 30, 500),
                new Encargo("E3", 8, 20, 500),
                new Encargo("E4", 12, 15, 500),
                new Encargo("E5", 3, 50, 500),
                new Encargo("E6", 6, 40, 500));

        Map<Encargo, Future<Justificante>> resultados = new LinkedHashMap<>();
        for (Encargo encargo : encargos) {
            Future<Justificante> futuro = pool.submit(new TareaImpresion(encargo, contador));
            resultados.put(encargo, futuro);
        }

        List<Justificante> completados = new ArrayList<>();
        List<Encargo> pendientes = new ArrayList<>();
        Map<Encargo, String> fallidos = new LinkedHashMap<>();

        for (Map.Entry<Encargo, Future<Justificante>> entrada : resultados.entrySet()) {
            Encargo encargo = entrada.getKey();
            try {
                Justificante j = entrada.getValue().get(500, TimeUnit.MILLISECONDS);
                completados.add(j);
                System.out.println("Justificante obtenido: " + j.getIdentificadorEncargo()
                        + " (" + j.getImporteTotalCentimos() + " cts, "
                        + j.getNombreHilo() + ")");
            } catch (TimeoutException e) {
                pendientes.add(encargo);
                System.out.println("Plazo vencido para " + encargo.getIdentificador());
            } catch (ExecutionException e) {
                String causa = e.getCause().toString();
                fallidos.put(encargo, causa);
                System.out.println("Fallo en " + encargo.getIdentificador() + ": " + causa);
            }
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        informador.shutdownNow();

        System.out.println();
        System.out.println("===== INFORME FINAL =====");
        int total = 0;
        System.out.println("Completados:");
        for (Justificante j : completados) {
            System.out.println("  " + j.getIdentificadorEncargo() + " - "
                    + j.getImporteTotalCentimos() + " cts - " + j.getNombreHilo());
            total += j.getImporteTotalCentimos();
        }
        System.out.println("Importe total: " + total + " cts");

        System.out.println("Pendientes (plazo vencido):");
        for (Encargo e : pendientes) {
            System.out.println("  " + e.getIdentificador());
        }

        System.out.println("Fallidos:");
        for (Map.Entry<Encargo, String> f : fallidos.entrySet()) {
            System.out.println("  " + f.getKey().getIdentificador() + " - " + f.getValue());
        }
    }
}
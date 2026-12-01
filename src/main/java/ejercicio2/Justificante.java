package ejercicio2;

public class Justificante {

    private final String identificadorEncargo;
    private final int importeTotalCentimos;
    private final String nombreHilo;

    public Justificante(String identificadorEncargo, int importeTotalCentimos, String nombreHilo) {
        if (identificadorEncargo == null || identificadorEncargo.isBlank()) {
            throw new IllegalArgumentException("El identificador del encargo es obligatorio.");
        }
        if (importeTotalCentimos < 0) {
            throw new IllegalArgumentException("El importe no puede ser negativo.");
        }
        if (nombreHilo == null || nombreHilo.isBlank()) {
            throw new IllegalArgumentException("El nombre del hilo es obligatorio.");
        }
        this.identificadorEncargo = identificadorEncargo;
        this.importeTotalCentimos = importeTotalCentimos;
        this.nombreHilo = nombreHilo;
    }

    public String getIdentificadorEncargo() {
        return identificadorEncargo;
    }

    public int getImporteTotalCentimos() {
        return importeTotalCentimos;
    }

    public String getNombreHilo() {
        return nombreHilo;
    }
}

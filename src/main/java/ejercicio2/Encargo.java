package ejercicio2;

public class Encargo {

    private final String identificador;
    private final int numeroFotografias;
    private final int precioFotografia;
    private final int ms;

    public Encargo(String identificador, int numeroFotografias,  int precioFotografia, int ms) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador es obligatorio.");
        }
        if (numeroFotografias < 1) {
            throw new IllegalArgumentException("El numero de fotografias debe ser positivo.");
        }
        if (precioFotografia <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }
        if (ms < 0) {
            throw new IllegalArgumentException("La duracion no puede ser negativa.");
        }
        this.identificador = identificador;
        this.numeroFotografias = numeroFotografias;
        this.precioFotografia = precioFotografia;
        this.ms = ms;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getNumeroFotografias() {
        return numeroFotografias;
    }

    public int getPrecioFotografia() {
        return precioFotografia;
    }

    public int getMs() {
        return ms;
    }
}

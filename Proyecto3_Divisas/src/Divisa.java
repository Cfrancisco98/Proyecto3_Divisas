
public class Divisa {

    // Atributos privados
    private double dolares;
    private double tasaHNL;
    private double tasaEUR;

    // Constructor
    public Divisa(double dolares, double tasaHNL, double tasaEUR) {
        setDolares(dolares);
        setTasaHNL(tasaHNL);
        setTasaEUR(tasaEUR);
    }

    // Validar y asignar cantidad en dólares
    public void setDolares(double dolares) {
        if (dolares < 0) {
            throw new IllegalArgumentException(
                "La cantidad en dolares no puede ser negativa."
            );
        }
        this.dolares = dolares;
    }

    // Validar y asignar tasa de lempiras
    public void setTasaHNL(double tasaHNL) {
        if (tasaHNL <= 0) {
            throw new IllegalArgumentException(
                "La tasa de lempiras debe ser mayor que cero."
            );
        }
        this.tasaHNL = tasaHNL;
    }

    // Validar y asignar tasa de euros
    public void setTasaEUR(double tasaEUR) {
        if (tasaEUR <= 0) {
            throw new IllegalArgumentException(
                "La tasa de euros debe ser mayor que cero."
            );
        }
        this.tasaEUR = tasaEUR;
    }

    // Métodos GET
    public double getDolares() {
        return dolares;
    }

    public double getTasaHNL() {
        return tasaHNL;
    }

    public double getTasaEUR() {
        return tasaEUR;
    }

    // Convertir dólares a lempiras
    public double convertirLempiras() {
        return dolares * tasaHNL;
    }

    // Convertir dólares a euros
    public double convertirEuros() {
        return dolares * tasaEUR;
    }
}

package player;

public class Oxigeno {
    private int oxigenoRestante;
    private int capacidadMaxima;

    /*
     * Constructor de Oxigeno.
     * @param Parametro: vacío
     * @return void
     */
    public Oxigeno() {
        oxigenoRestante = 60;
        capacidadMaxima = 60;
    }

    /*
     * Se encarga de descontar oxigeno al oxígeno restante.
     * @param Parametro: int
     * @return void
     */
    public void consumirO2(int unidades) {
        oxigenoRestante -= unidades;
    }

    /*
     * Se encarga de recargar el oxígeno restante.
     * @param Parametro: vacío
     * @return void
     */
    public void recargarCompleto() {
        oxigenoRestante = capacidadMaxima;
    }

    /*
     * Se encarga de vaciar el oxígeno restante.
     * @param Parametro: vacío
     * @return void
     */
    public void vaciar() {
        oxigenoRestante = 0;
    }

    /*
     * Se encarga de aumentar la capacidad de oxígeno.
     * @param Parametro: vacío
     * @return void
     */
    public void mejorarCapacidad() {
        capacidadMaxima += 30;
        oxigenoRestante += 30;
    }

    /*
     * Se encarga de entregar el valor del atributo "capacidadMaxima"
     * @param Parametro: int
     * @return void
     */
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    /*
     * Se encarga de entregar el valor del atributo "oxigenoRestante"
     * @param Parametro: int
     * @return void
     */
    public int getOxigenoRestante() {
        return oxigenoRestante;
    }

    /*
     * Se encarga de entregar "true" si el valor de oxigeno restante es menos o igual a 0, de otro modo entrega "false";
     * @param Parametro: boolean
     * @return void
     */
    public boolean isEmpty() {
        return oxigenoRestante <= 0;
    }
}

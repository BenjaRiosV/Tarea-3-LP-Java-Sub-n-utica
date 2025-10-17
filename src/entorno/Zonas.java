package entorno;

public class Zonas {
    private NaveEstrellada NaveEstrellada;
    private ZonaArrecife ZonaArrecife;
    private ZonaProfunda ZonaProfunda;
    private ZonaVolcanica ZonaVolcanica;

    /*
     * Constructor de la clase Zonas. Se encarga de instanciar las cuatro zonas únicas del juego.
     * @param Parametro: vacío
     * @return void
     */
    public Zonas() {
        NaveEstrellada = new NaveEstrellada();
        ZonaArrecife = new ZonaArrecife();
        ZonaProfunda = new ZonaProfunda();
        ZonaVolcanica = new ZonaVolcanica();
    }

    /*
     * Se encarga de entregar la instancia única de la Nave Estrellada.
     * @param Parametro: vacío
     * @return NaveEstrellada
     */
    public NaveEstrellada getNaveEstrellada() {
        return NaveEstrellada;
    }

    /*
     * Se encarga de entregar la instancia única de la Zona Arrecife.
     * @param Parametro: vacío
     * @return ZonaArrecife
     */
    public ZonaArrecife getZonaArrecife() {
        return ZonaArrecife;
    }

    /*
     * Se encarga de entregar la instancia única de la Zona Profunda.
     * @param Parametro: vacío
     * @return ZonaProfunda
     */
    public ZonaProfunda getZonaProfunda() {
        return ZonaProfunda;
    }

    /*
     * Se encarga de entregar la instancia única de la Zona Volcánica.
     * @param Parametro: vacío
     * @return ZonaVolcanica
     */
    public ZonaVolcanica getZonaVolcanica() {
        return ZonaVolcanica;
    }
}
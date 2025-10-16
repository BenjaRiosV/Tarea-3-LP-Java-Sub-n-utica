package entorno;

public class Zonas {
    private NaveEstrellada NaveEstrellada;
    private ZonaArrecife ZonaArrecife;
    private ZonaProfunda ZonaProfunda;
    private ZonaVolcanica ZonaVolcanica;

    public Zonas() {
        NaveEstrellada = new NaveEstrellada();
        ZonaArrecife = new ZonaArrecife();
        ZonaProfunda = new ZonaProfunda();
        ZonaVolcanica = new ZonaVolcanica();
    }

    public NaveEstrellada getNaveEstrellada() {
        return NaveEstrellada;
    }

    public ZonaArrecife getZonaArrecife() {
        return ZonaArrecife;
    }

    public ZonaProfunda getZonaProfunda() {
        return ZonaProfunda;
    }

    public ZonaVolcanica getZonaVolcanica() {
        return ZonaVolcanica;
    }
}

package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public abstract class Zona {
    final public String nombre;
    final private int profundidadMin;
    final private int profundidadMax;
    final private EnumSet<ItemTipo> recursos;
    final private int Nmin;
    final private int Nmax;

    /*
     * Constructor de la clase abstracta Zona. Inicializa los límites de profundidad, recursos disponibles y los parámetros Nmin y Nmax.
     * @param Parametros: String, int, int, EnumSet<ItemTipo>, int, int
     * @return void
     */
    public Zona(String nombre, int profundidadMin, int profundidadMax, EnumSet<ItemTipo> recursos, int Nmin, int Nmax) {
        this.nombre = nombre;
        this.profundidadMin = profundidadMin;
        this.profundidadMax = profundidadMax;
        this.recursos = recursos;
        this.Nmin = Nmin;
        this.Nmax = Nmax;
    }

    /*
     * Se encarga de cambiar la zona actual del jugador basándose en su profundidad actual.
     * @param Parametro: Jugador
     * @return void
     */
    public void entrar(Jugador jugador) {
        if (jugador.getProfundidadActual() == 0) {
            jugador.setZonaActual(jugador.getZonas().getNaveEstrellada());
        }
        else if (jugador.getProfundidadActual() < 200) {
            jugador.setZonaActual(jugador.getZonas().getZonaArrecife());
        }
        else if (jugador.getProfundidadActual() < 1000) {
            jugador.setZonaActual(jugador.getZonas().getZonaProfunda());
        }
        else {
            jugador.setZonaActual(jugador.getZonas().getZonaVolcanica());
        }
    }

    /*
     * Método abstracto que define la lógica de exploración específica para cada zona.
     * @param Parametro: Jugador
     * @return void
     */
    public abstract void explorar(Jugador jugador);

    /*
     * Método abstracto que define la lógica para la obtención de un recurso aleatorio en cada zona.
     * @param Parametro: Jugador
     * @return void
     */
    public abstract void recursoAleatorio(Jugador jugador);

    /*
     * Se encarga de calcular la profundidad normalizada 'd' [0, 1] en base a la profundidad actual 'z' dentro de los límites de la zona.
     * Fórmula: d = (z - Zmin) / max(1, Zmax - Zmin)
     * @param Parametro: int (profundidad actual z)
     * @return double
     */
    public double profundidadNormalizada(int z) {
        int rango = profundidadMax - profundidadMin;
        double divisor = Math.max(1.0, (double)rango);
        double numerador = (double)z - profundidadMin;
        
        return Math.max(0.0, Math.min(1.0, numerador / divisor));
    }

    /*
     * Método abstracto que calcula la presión aplicada al jugador en esta zona.
     * @param Parametro: Jugador
     * @return double
     */
    public abstract double presion(Jugador jugador);

    /*
     * Se encarga de calcular el coste de oxígeno por la acción de explorar.
     * Fórmula: Cexplorar(d) = [12 + 10*d + pres(d)]
     * @param Parametro: Jugador
     * @return int
     */
    public int Cexplorar(Jugador jugador) {
        double d = profundidadNormalizada(jugador.getProfundidadActual());
        double presionAplicada = presion(jugador);
        double costoCalculado = 12.0 + (10.0 * d) + presionAplicada;

        return (int) Math.ceil(costoCalculado);
    }

    /*
     * Se encarga de calcular el coste de oxígeno por la acción de recolectar.
     * Fórmula: Crecolectar(d) = [10 + 6*d + pres(d)]
     * @param Parametro: Jugador
     * @return int
     */
    public int Crecolectar(Jugador jugador) {
        double d = profundidadNormalizada(jugador.getProfundidadActual());
        double presionAplicada = presion(jugador);
        double costoCalculado = 10.0 + (6.0 * d) + presionAplicada;
        
        return (int) Math.ceil(costoCalculado);
    }

    /*
     * Se encarga de calcular el coste de oxígeno por la acción de mover la profundidad.
     * Fórmula: Cmover(d, DeltaZ) = [(3 + 3*d) * |DeltaZ| / 50m]
     * @param Parametros: Jugador, int (desplazamiento)
     * @return int
     */
    public int Cmover(Jugador jugador, int desplazamiento) {
        double d = profundidadNormalizada(jugador.getProfundidadActual());
        double unidadesDeMovimiento = Math.abs((double)desplazamiento) / 50.0;
        double costoCalculado = (3.0 + 3.0 * d) * unidadesDeMovimiento;

        return (int) Math.ceil(costoCalculado);
    }

    /*
     * Se encarga de calcular la cantidad de unidades de recurso obtenidas por recolección en esta zona.
     * Fórmula: n(d) = max(1, [Nmin + (Nmax - Nmin)*d])
     * @param Parametro: int (profundidad actual z)
     * @return int
     */
    public int unidadesObtenidas(int z) {
        double d = profundidadNormalizada(z);
        double valorAproximar = (double)Nmin + ((double)Nmax - Nmin) * d;
        int cantidadCalculada = (int) Math.floor(valorAproximar);

        return Math.max(1, cantidadCalculada);
    }

    /*
     * Se encarga de entregar el nombre de la zona.
     * @param Parametro: vacío
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /*
     * Se encarga de entregar la profundidad mínima de la zona.
     * @param Parametro: vacío
     * @return int
     */
    public int getProfundidadMin() {
        return profundidadMin;
    }

    /*
     * Se encarga de entregar la profundidad máxima de la zona.
     * @param Parametro: vacío
     * @return int
     */
    public int getProfundidadMax() {
        return profundidadMax;
    }

    /*
     * Se encarga de entregar el parámetro Nmin para el cálculo de unidades obtenidas.
     * @param Parametro: vacío
     * @return int
     */
    public int getNmin() {
        return Nmin;
    }

    /*
     * Se encarga de entregar el parámetro Nmax para el cálculo de unidades obtenidas.
     * @param Parametro: vacío
     * @return int
     */
    public int getNmax() {
        return Nmax;
    }

    /*
     * Se encarga de entregar el conjunto de recursos disponibles en la zona.
     * @param Parametro: vacío
     * @return EnumSet<ItemTipo>
     */
    public EnumSet<ItemTipo> getRecursos() {
        return recursos;
    }
}
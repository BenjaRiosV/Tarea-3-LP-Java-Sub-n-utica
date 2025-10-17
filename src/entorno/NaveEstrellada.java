package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class NaveEstrellada extends Zona {
    private boolean moduloEncontrado;

    /*
     * Constructor de la Nave Estrellada. Inicializa la zona a 0m de profundidad, los recursos disponibles
     * y la bandera del Módulo de Profundidad.
     * @param Parametro: vacío
     * @return void
     */
    public NaveEstrellada() { 
        super("Nave Estrellada", 0, 0, EnumSet.of(ItemTipo.CABLES, ItemTipo.PIEZAS_METAL), 1, 4);
        moduloEncontrado = false;
    }

    /*
     * Se encarga de la lógica de exploración de la zona. 
     * Tiene un 25% de probabilidad de encontrar el MODULO_PROFUNDIDAD (si no ha sido encontrado antes).
     * @param Parametro: Jugador
     * @return void
     */
    public void explorar(Jugador jugador) {
        if (!moduloEncontrado && Math.random() <= 0.25) {
            moduloEncontrado = true;
            jugador.agregarItemInventario(ItemTipo.MODULO_PROFUNDIDAD, 1);
            jugador.mensajes = "Encontraste el Modulo de Profundidad.";
            return;
        }
        recursoAleatorio(jugador);
    }

    /*
     * Se encarga de la lógica de obtención de un recurso aleatorio (CABLES o PIEZAS_METAL),
     * cuando la exploración no resulta en el MODULO_PROFUNDIDAD.
     * @param Parametro: Jugador
     * @return void
     */
    public void recursoAleatorio(Jugador jugador) {
        double d = super.profundidadNormalizada(jugador.getProfundidadActual());
        double probabilidad = Math.random();
        
        double valorLoot = super.getNmin() * d; 
        int cantidadLoot = (int) Math.floor(valorLoot);
        int cantidad = Math.max(1, cantidadLoot); 

        ItemTipo recurso;

        if (probabilidad <= 0.5) {
            recurso = ItemTipo.CABLES;
        }
        else {
            recurso = ItemTipo.PIEZAS_METAL;
        }

        jugador.agregarItemInventario(recurso, cantidad);
        jugador.mensajes = "Sola haz podido encontrar " + cantidad + " de " + recurso + ".";
    }

    /*
     * Se encarga de entregar un booleano que representa si el módulo de profundidad ha sido encontrado.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean moduloEncontrado() {
        return moduloEncontrado;
    }

    /*
     * Se encarga de modificar el atributo "moduloEncontrado" a false (se pierde el módulo).
     * @param Parametro: vacío
     * @return void
     */
    public void moduloPerdido() {
        moduloEncontrado = false;
    }

    /*
     * Se encarga de calcular el coste de presión por estar en esta zona. Siempre retorna 0.
     * @param Parametro: Jugador
     * @return double
     */
    public double presion(Jugador jugador) {
        return 0;
    }
}
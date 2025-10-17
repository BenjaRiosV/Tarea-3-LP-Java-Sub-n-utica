package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class ZonaVolcanica extends Zona {
    private boolean planoEncontrado;

    /*
     * Constructor de la Zona Volcánica. Inicializa la profundidad, los recursos disponibles y la bandera del PLANO_NAVE.
     * @param Parametro: vacío
     * @return void
     */
    public ZonaVolcanica() { 
        super("Zona Volcanica", 1000, 1500, EnumSet.of(ItemTipo.TITANIO, ItemTipo.SULFURO, ItemTipo.URANIO), 3, 8);
        planoEncontrado = false;
    } 

    /*
     * Se encarga de la lógica de exploración de la zona. Tiene un 15% de probabilidad de encontrar el PLANO_NAVE (si no ha sido encontrado antes).
     * @param Parametro: Jugador
     * @return void
     */
    public void explorar(Jugador jugador) {
        if (!planoEncontrado && Math.random() <= 0.15) {
            planoEncontrado = true;
            jugador.agregarItemInventario(ItemTipo.PLANO_NAVE, 1);
            jugador.setTienePlanos();
            int gastoOxigeno = jugador.getZonaActual().Cexplorar(jugador);
            jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
            jugador.mensajes = "¡Encontraste los Planos de la Nave! Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
            return;
        }
        recursoAleatorio(jugador);
    }

    /*
     * Se encarga de la lógica de obtención de un recurso aleatorio disponible en la zona, cuando la exploración no resulta en un ítem de progresión. Aplica el consumo de O2.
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
        int gastoOxigeno = jugador.getZonaActual().Cexplorar(jugador);
        
        if (probabilidad <= 0.33) {
            recurso = ItemTipo.TITANIO;
        }
        else if (probabilidad <= 0.66) {
            recurso = ItemTipo.SULFURO;
        }
        else {
            recurso = ItemTipo.URANIO;
        }
        jugador.agregarItemInventario(recurso, cantidad);
        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Sola haz podido encontrar " + cantidad + " de " + recurso + ". Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
    }

    /*
     * Se encarga de entregar un booleano que representa si el PLANO_NAVE ha sido encontrado en esta zona.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean planoEncontrado() {
        return planoEncontrado;
    }

    /*
     * Se encarga de modificar el atributo "planoEncontrado" a true.
     * @param Parametro: vacío
     * @return void
     */
    public void setPlanoEncontrado() {
        planoEncontrado = true;
    }

    /*
     * Se encarga de modificar el atributo "planoEncontrado" a false (se pierden los planos).
     * @param Parametro: vacío
     * @return void
     */
    public void perderPlanos() {
        planoEncontrado = false;
    }

    /*
     * Se encarga de calcular el coste de presión por estar en esta zona. Retorna infinito si el jugador no tiene la Mejora de Tanque.
     * @param Parametro: Jugador
     * @return double
     */
    public double presion(Jugador jugador) {
        if (jugador.mejoraTanque()) {
            return 0;
        }
        return Double.POSITIVE_INFINITY;
    }
}
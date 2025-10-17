package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class ZonaProfunda extends Zona {
    private int presion;

    /*
     * Constructor de la Zona Profunda. Inicializa la profundidad (200m - 999m), los recursos
     * disponibles y la presión base (10).
     * @param Parametro: vacío
     * @return void
     */
    public ZonaProfunda() { 
        super("Zona Profunda", 200, 999, EnumSet.of(ItemTipo.PLATA, ItemTipo.ORO, ItemTipo.ACERO, ItemTipo.DIAMANTE, ItemTipo.MAGNETITA), 2, 6);
        presion = 10;
    }

    /*
     * Se encarga de la lógica de exploración de la zona, que por defecto es encontrar un recurso aleatorio.
     * @param Parametro: Jugador
     * @return void
     */
    public void explorar(Jugador jugador) {
        recursoAleatorio(jugador);
    }

    /*
     * Se encarga de la lógica de obtención de un recurso aleatorio disponible en la zona.
     * La probabilidad está distribuida uniformemente entre los 5 recursos disponibles. Aplica el consumo de O2.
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
        
        if (probabilidad <= 0.2) {
            recurso = ItemTipo.PLATA;
        }
        else if (probabilidad <= 0.4) {
            recurso = ItemTipo.ORO;
        }
        else if (probabilidad <= 0.6) {
            recurso = ItemTipo.ACERO;
        }
        else if (probabilidad <= 0.8){
            recurso = ItemTipo.DIAMANTE;
        }
        else {
            recurso = ItemTipo.MAGNETITA;
        }
        jugador.agregarItemInventario(recurso, cantidad);
        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Sola haz podido encontrar " + cantidad + " de " + recurso + ". Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
    }

    /*
     * Se encarga de entregar la presión base de la zona.
     * @param Parametro: vacío
     * @return int
     */
    public int getPresion() {
        return presion;
    }

    /*
     * Se encarga de calcular el coste de presión por estar en esta zona. Retorna 0 si el jugador tiene la Mejora de Tanque.
     * Si no tiene la mejora, aplica la fórmula: presion + 6*d.
     * @param Parametro: Jugador
     * @return double
     */
    public double presion(Jugador jugador) {
        if (jugador.mejoraTanque()) {
            return 0;
        }
        return this.presion + 6*profundidadNormalizada(jugador.getProfundidadActual());
    }
}
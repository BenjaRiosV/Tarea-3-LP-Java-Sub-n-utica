package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class ZonaArrecife extends Zona {
    private int piezasTanque;

    /*
     * Constructor de la Zona Arrecife. Inicializa la profundidad (0m - 199m), los recursos
     * disponibles y el stock de Piezas de Tanque (3).
     * @param Parametro: vacío
     * @return void
     */
    public ZonaArrecife() { 
        super("Zona Arrecife", 0, 199, EnumSet.of(ItemTipo.CUARZO, ItemTipo.SILICIO, ItemTipo.COBRE), 1, 3);
        piezasTanque = 3;
    }

    /*
     * Se encarga de la lógica principal de exploración de la zona. 
     * Tiene un 30% de probabilidad de encontrar una PIEZA_TANQUE (si quedan en stock).
     * @param Parametro: Jugador
     * @return void
     */
    public void explorar(Jugador jugador) {
        if (quedanPiezasTanque() && Math.random() <= 0.30) {
            piezaTanqueEncontrada();
            jugador.agregarItemInventario(ItemTipo.PIEZA_TANQUE, 1);
            int gastoOxigeno = jugador.getZonaActual().Cexplorar(jugador);
            jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
            jugador.mensajes = "Encontraste una Pieza de Tanque. Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
            return;
        }
        recursoAleatorio(jugador);
    }

    /*
     * Se encarga de la lógica de obtención de un recurso aleatorio disponible en la zona (CUARZO, SILICIO o COBRE),
     * cuando la exploración no resulta en una PIEZA_TANQUE. Aplica el consumo de O2.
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
            recurso = ItemTipo.CUARZO;
        }
        else if (probabilidad <= 0.66) {
            recurso = ItemTipo.SILICIO;
        }
        else {
            recurso = ItemTipo.COBRE;
        }
        jugador.agregarItemInventario(recurso, cantidad);
        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Sola haz podido encontrar " + cantidad + " de " + recurso + ". Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
    }

    /*
     * Se encarga de entregar un booleano que representa si quedan Piezas de Tanque en stock en la zona.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean quedanPiezasTanque() {
        return piezasTanque > 0;
    }

    /*
     * Se encarga de disminuir en 1 el stock de Piezas de Tanque disponibles en la zona.
     * @param Parametro: vacío
     * @return void
     */
    public void piezaTanqueEncontrada() {
        piezasTanque--;
    }

    /*
     * Se encarga de reponer el stock de Piezas de Tanque. Se usa al morir, si el jugador pierde las piezas.
     * @param Parametro: int
     * @return void
     */
    public void reponerPiezasTanque(int cantidad) {
        piezasTanque += cantidad;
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
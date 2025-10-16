package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class ZonaProfunda extends Zona {
    private int presion = 10;

    public ZonaProfunda() { 
        super("Zona Profunda", 200, 999, EnumSet.of(ItemTipo.PLATA, ItemTipo.ORO, ItemTipo.ACERO, ItemTipo.DIAMANTE, ItemTipo.MAGNETITA), 2, 6);
    }

    public void explorar(Jugador jugador) {
        recursoAleatorio(jugador);
    }

    public void recursoAleatorio(Jugador jugador) {
        double d = super.profundidadNormalizada(jugador.getProfundidadActual());
        double probabilidad = Math.random();
        int max = (int)(d * getNmin());
        ItemTipo recurso;
        int gastoOxigeno = jugador.getZonaActual().Cexplorar(jugador);

        if (max < 1) {
            max = 1;
        }
        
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
        jugador.agregarItemInventario(recurso, max);
        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Sola haz podido encontrar " + max + " de " + recurso + ". Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
    }

    public int getPresion() {
        return presion;
    }

    public double presion(Jugador jugador) {
        if (jugador.mejoraTanque()) {
            return 0;
        }
        return this.presion + 6*profundidadNormalizada(jugador.getProfundidadActual());
    }
}

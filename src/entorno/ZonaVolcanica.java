package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class ZonaVolcanica extends Zona {
    private boolean planoEncontrado;

    public ZonaVolcanica() { 
        super("Zona Volcanica", 1000, 1500, EnumSet.of(ItemTipo.TITANIO, ItemTipo.SULFURO, ItemTipo.URANIO), 3, 8);
        planoEncontrado = false;
    } 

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

    public void recursoAleatorio(Jugador jugador) {
        double d = super.profundidadNormalizada(jugador.getProfundidadActual());
        double probabilidad = Math.random();
        int max = (int)(d * getNmin());
        ItemTipo recurso;
        int gastoOxigeno = jugador.getZonaActual().Cexplorar(jugador);

        if (max < 1) {
            max = 1;
        }
        
        if (probabilidad <= 0.33) {
            recurso = ItemTipo.TITANIO;
        }
        else if (probabilidad <= 0.66) {
            recurso = ItemTipo.SULFURO;
        }
        else {
            recurso = ItemTipo.URANIO;
        }
        jugador.agregarItemInventario(recurso, max);
        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Sola haz podido encontrar " + max + " de " + recurso + ". Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
    }

    public boolean planoEncontrado() {
        return planoEncontrado;
    }

    public void setPlanoEncontrado() {
        planoEncontrado = true;
    }

    public void perderPlanos() {
        planoEncontrado = false;
    }

    public double presion(Jugador jugador) {
        if (jugador.mejoraTanque()) {
            return 0;
        }
        return Double.POSITIVE_INFINITY;
    }
}

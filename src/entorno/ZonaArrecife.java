package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class ZonaArrecife extends Zona {
    private int piezasTanque;

    public ZonaArrecife() { 
        super("Zona Arrecife", 0, 199, EnumSet.of(ItemTipo.CUARZO, ItemTipo.SILICIO, ItemTipo.COBRE), 1, 3);
        piezasTanque = 3;
    }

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
            recurso = ItemTipo.CUARZO;
        }
        else if (probabilidad <= 0.66) {
            recurso = ItemTipo.SILICIO;
        }
        else {
            recurso = ItemTipo.COBRE;
        }
        jugador.agregarItemInventario(recurso, max);
        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Sola haz podido encontrar " + max + " de " + recurso + ". Y consumiste " + gastoOxigeno + " segundos de Oxígeno.";
    }

    public boolean quedanPiezasTanque() {
        return piezasTanque > 0;
    }

    public void piezaTanqueEncontrada() {
        piezasTanque--;
    }

    public void reponerPiezasTanque(int cantidad) {
        piezasTanque += cantidad;
    }

    public double presion(Jugador jugador) {
        return 0;
    }
}

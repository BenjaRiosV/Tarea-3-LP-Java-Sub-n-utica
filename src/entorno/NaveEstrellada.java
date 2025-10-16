package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public class NaveEstrellada extends Zona {
    private boolean moduloEncontrado;

    public NaveEstrellada() { 
        super("Nave Estrellada", 0, 0, EnumSet.of(ItemTipo.CABLES, ItemTipo.PIEZAS_METAL), 1, 4);
        moduloEncontrado = false;
    }

    public void explorar(Jugador jugador) {
        if (!moduloEncontrado && Math.random() <= 0.25) {
            moduloEncontrado = true;
            jugador.agregarItemInventario(ItemTipo.MODULO_PROFUNDIDAD, 1);
            jugador.mensajes = "Encontraste el Modulo de Profundidad.";
            return;
        }
        recursoAleatorio(jugador);
    }

    public void recursoAleatorio(Jugador jugador) {
        double d = super.profundidadNormalizada(jugador.getProfundidadActual());
        double probabilidad = Math.random();
        int max = (int)(d * getNmin());
        ItemTipo recurso;

        if (max < 1) {
            max = 1;
        }
        
        if (probabilidad <= 0.5) {
            recurso = ItemTipo.CABLES;
        }
        else {
            recurso = ItemTipo.PIEZAS_METAL;
        }

        jugador.agregarItemInventario(recurso, max);
        jugador.mensajes = "Sola haz podido encontrar " + max + " de " + recurso + ".";
    }

    public boolean moduloEncontrado() {
        return moduloEncontrado;
    }

    public void moduloPerdido() {
        moduloEncontrado = false;
    }

    public double presion(Jugador jugador) {
        return 0;
    }
}

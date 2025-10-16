package objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import player.Jugador;

public abstract class Vehiculo {
    private List<Item> bodega;
    private int profundidadActual;

    public Vehiculo(List<Item> bodega, int profundidadActual) {
        this.bodega = bodega;
        this.profundidadActual = profundidadActual;
    }

    public void transferirObjetos(Jugador jugador) {
        List<Item> itemsATransferir = new ArrayList<>(getBodega());

        if (itemsATransferir.isEmpty()) {
            jugador.mensajes = "La Bodega está vacía. No hay nada que transferir.";
            return;
        }

        for (Item item : itemsATransferir) {
            jugador.agregarItemInventario(item);
        }
        getBodega().clear();
        jugador.mensajes = "Todos los items han sido transferidos.";
    }

    public int getProfundidadActual() {
        return profundidadActual;
    }

    public void setProfundidadActual(int nuevaProfundidad) {
        this.profundidadActual = nuevaProfundidad;
    }

    public List<Item> getBodega() {
        return bodega;
    }

    public void agregarItemBodega(Item item) {
        for (Item itemExistente : bodega) {
            if (itemExistente.getTipo() == item.getTipo()) {
                itemExistente.aumentarCantidad(item.getCantidad());
                return;
            }
        }
        bodega.add(item);
        ordenarBodegaPorTipo();
        return;
    }

    public void ordenarBodegaPorTipo() {
        Collections.sort(this.bodega);
    }
}

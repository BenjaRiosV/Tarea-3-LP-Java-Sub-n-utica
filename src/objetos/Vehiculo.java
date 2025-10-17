package objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import player.Jugador;

/**
 * Clase abstracta que sirve como plantilla base para todos los vehículos (Nave Exploradora y Robot Excavador).
 * Define la estructura de almacenamiento (bodega) y la posición del vehículo.
 */
public abstract class Vehiculo {
    private List<Item> bodega;
    private int profundidadActual;

    /*
     * Constructor de la clase abstracta Vehiculo. Inicializa la bodega y la profundidad.
     * @param Parametros: List<Item>, int
     * @return void
     */
    public Vehiculo(List<Item> bodega, int profundidadActual) {
        this.bodega = bodega;
        this.profundidadActual = profundidadActual;
    }

    /*
     * Se encarga de transferir todos los items de la bodega del vehículo al inventario del jugador.
     * La bodega se vacía después de la transferencia.
     * @param Parametro: Jugador
     * @return void
     */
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

    /*
     * Se encarga de entregar la profundidad actual del vehículo.
     * @param Parametro: vacío
     * @return int
     */
    public int getProfundidadActual() {
        return profundidadActual;
    }

    /*
     * Se encarga de modificar la profundidad actual del vehículo.
     * @param Parametro: int
     * @return void
     */
    public void setProfundidadActual(int nuevaProfundidad) {
        this.profundidadActual = nuevaProfundidad;
    }

    /*
     * Se encarga de entregar la lista de items que componen la bodega del vehículo.
     * @param Parametro: vacío
     * @return List<Item>
     */
    public List<Item> getBodega() {
        return bodega;
    }

    /*
     * Se encarga de agregar un item a la bodega del vehículo. Verifica la existencia del item,
     * si existe aumenta la cantidad, si no existe lo agrega como un nuevo item.
     * @param Parametro: Item
     * @return void
     */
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

    /*
     * Se encarga de ordenar la lista de items de la bodega por el tipo de item.
     * @param Parametro: vacío
     * @return void
     */
    public void ordenarBodegaPorTipo() {
        Collections.sort(this.bodega);
    }
}
package objetos;

public class Item implements Comparable<Item> {
    private ItemTipo tipo;
    private int cantidad;

    /*
     * Constructor para la creación de un nuevo item o stack de recurso.
     * @param Parametros: ItemTipo, int
     * @return void
     */
    public Item (ItemTipo tipo, int cantidad) {
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    /*
     * Se encarga de aumentar la cantidad del item.
     * @param Parametro: int
     * @return void
     */
    public void aumentarCantidad(int cantidad) {
        this.cantidad += cantidad;
    }

    /*
     * Se encarga de disminuir la cantidad del item.
     * @param Parametro: int
     * @return void
     */
    public void disminuirCantidad(int cantidad) {
        this.cantidad -= cantidad;
    }

    /*
     * Se encarga de entregar el tipo de item.
     * @param Parametro: vacío
     * @return ItemTipo
     */
    public ItemTipo getTipo() {
        return tipo;
    }

    /*
     * Se encarga de entregar la cantidad actual del item.
     * @param Parametro: vacío
     * @return int
     */
    public int getCantidad() {
        return cantidad;
    }

    /*
     * Implementación del método compareTo de la interfaz Comparable. Se encarga de comparar dos items basándose en el orden de declaración de su ItemTipo.
     * @param Parametro: Item
     * @return int
     */
    @Override
    public int compareTo(Item otroItem) {
        return this.tipo.compareTo(otroItem.getTipo());
    }
}
package objetos;

public class Item implements Comparable<Item> {
    private ItemTipo tipo;
    private int cantidad;

    public Item (ItemTipo tipo, int cantidad) {
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public void aumentarCantidad(int cantidad) {
        this.cantidad += cantidad;
    }

    public void disminuirCantidad(int cantidad) {
        this.cantidad -= cantidad;
    }

    public ItemTipo getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public int compareTo(Item otroItem) {
        return this.tipo.compareTo(otroItem.getTipo());
    }
}

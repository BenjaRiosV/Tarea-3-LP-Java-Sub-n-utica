package player;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import objetos.NaveExploradora;
import objetos.RobotExcavador;
import objetos.AccesoProfundidad;
import objetos.Item;
import entorno.Zona;
import entorno.Zonas;
import objetos.ItemTipo;

public class Jugador implements AccesoProfundidad {
    private Oxigeno tanqueOxigeno;
    private List<Item> inventario;
    private Zona zonaActual;
    private int profundidadActual;
    private NaveExploradora nave;
    private RobotExcavador robot;
    private boolean tienePlanos;
    private boolean trajeTermico;
    private boolean mejoraTanque;
    private boolean enNaveExploradora;
    private boolean RobotExcavador;
    private Zonas zonas;
    private int accionNaveEstrellada;
    private boolean victoria;
    public String mensajes;

    /*
     * Constructor del jugador.
     * @param Parametro: Zonas
     * @return void
     */
    public Jugador(Zonas zonas) {
        tanqueOxigeno = new Oxigeno();
        inventario = new ArrayList<>();
        this.zonaActual = zonas.getZonaArrecife();
        profundidadActual = 0;
        tienePlanos = false;
        nave = new NaveExploradora();
        trajeTermico = false;
        mejoraTanque = false;
        enNaveExploradora = true;
        RobotExcavador = false;
        this.zonas = zonas;
        accionNaveEstrellada = 0;
        victoria = false;
        mensajes = new String();
    }

    /*
     * Se encarga de imprimir el estado del jugador a modo de HUD.
     * @param Parametro: vacío
     * @return void
     */
    public void verEstadoJugador() {
        System.out.println("↓ Nave Estrellada                                                                                                                                Lecho Maríno");
        System.out.println("0m     Arrecife    200m                               Zona Profunda                               1000m                Zona Volcánica               1500m");
        System.out.println("|-------------------|-------------------------------------------------------------------------------|-------------------------------------------------|");

        if (enNaveExploradora) {
            for (int i = 0; i < getNave().getProfundidadActual() / 10; i++) {System.out.print(" ");}
            System.out.println("↑" + getNave().getProfundidadActual() + "m Jugador/Nave");
        }
        else {
            for (int i = 0; i < getNave().getProfundidadActual() / 10; i++) {System.out.print(" ");}
            System.out.println("↑" + getNave().getProfundidadActual() + "m Nave");

            for (int i = 0; i < getProfundidadActual() / 10; i++) {System.out.print(" ");}
            System.out.println("↑" + getProfundidadActual() + "m Jugador");
        }

        if (RobotExcavador) {
            for (int i = 0; i < getRobotExcavador().getProfundidadActual() / 10; i++) {System.out.print(" ");}
            System.out.print("↑" + getRobotExcavador().getProfundidadActual() + "m Robot");
            if (!robot.funcionando()) {
                System.out.print(" (Averiado)");
            }
            System.out.println("");
        }
        System.out.println("");
        
        System.out.print("Zona actual: " + getZonaActual().nombre);
        if (enNaveExploradora()) {
            System.out.println(" | Dentro de la Nave");
        }
        else {
            System.out.println(" | Fuera de la Nave");
        }

        System.out.print("Inventario: ");
        if (getInventario().size() == 0) {
            System.out.print("vacío");
        }
        for (Item item: getInventario()) {
            System.out.print(item.getTipo() + ": " + item.getCantidad() + " | ");
        }
        System.out.println("");

        if (enNaveExploradora()) {
            System.out.print("Bodega: ");
            if (getNave().getBodega().size() == 0) {
                System.out.print("vacía");
            }
            for (Item item: getNave().getBodega()) {
                System.out.print(item.getTipo() + ": " + item.getCantidad() + " | ");
            }
            System.out.println("");
        }

        System.out.print("Artefactos: ");
        if (mejoraTanque()) {
            System.out.print("Mejora de Tanque | ");
        }
        if (trajeTermico()) {
            System.out.print("Traje térmico | ");
        }
        if (getNave().moduloInstalado()) {
            System.out.print("Modulo Profundidad");
        }
        if (!mejoraTanque() && !trajeTermico() && !getNave().moduloInstalado()) {
            System.out.print("Aún no tienes artefactos.");
        }
        System.out.println("");
        
        System.out.print("Oxígeno:  ");
        System.out.print("0% |");
        if (getTanqueOxigeno().getOxigenoRestante() == getTanqueOxigeno().getCapacidadMaxima()) {
            System.out.println("##############################| 100%  (" + tanqueOxigeno.getOxigenoRestante() + " segundos)");
        }
        else {
            int cantidadImpresa = 0;
            for (int i = 0; i <= (((getTanqueOxigeno().getOxigenoRestante() * 100) / getTanqueOxigeno().getCapacidadMaxima()) * 30) / 100; i++) {
                System.out.print("#");
                cantidadImpresa++;
            }
            while (cantidadImpresa < 30) {
                System.out.print("-");
                cantidadImpresa++;
            }
            System.out.println("| 100%  (" + tanqueOxigeno.getOxigenoRestante() + " segundos)");
        }

        System.out.println("");
    }

    /*
     * Se encarga de modificar el atributo "zonaActual" por la zona que sea entregada por el parametro.
     * @param Parametro: Zona
     * @return void
     */
    public void setZonaActual(Zona nuevaZona) {
        this.zonaActual = nuevaZona;
    }

    /*
     * Se encarga de verificar que el jugador pueda ingresar a la profundidad requerida por parametro.
     * @param Parametro: int
     * @return boolean
     */
    public boolean puedeAcceder(int requerido) {
        int profundidadSoportadaJugador = 999;
        if (trajeTermico && mejoraTanque) {
            return true;
        }
        return requerido <= profundidadSoportadaJugador;
    }

    /*
     * Se encarga de agregar items al inventario. Verifica que exista un item en el inventario, si no existe se agrega, y si existe, aumenta la cantidad del item. Debe especificar ItemTipo y cantidad.
     * @param Parametros: ItemTipo, int.
     * @return void
     */
    public void agregarItemInventario(ItemTipo recurso, int cantidad) {
        for (Item itemExistente : inventario) {
            if (itemExistente.getTipo() == recurso) {
                itemExistente.aumentarCantidad(cantidad);
                return;
            }
        }
        Item item = new Item(recurso, cantidad);
        inventario.add(item);
        ordenarInventarioPorTipo();
        return;
    }

    /*
     * Se encarga de agregar items al inventario. Verifica que exista un item en el inventario, si no existe se agrega, y si existe, aumenta la cantidad del item. Recibe un tipo de dato Item.
     * @param Parametro: Item
     * @return void
     */
    public void agregarItemInventario(Item item) {
        for (Item itemExistente : inventario) {
            if (itemExistente.getTipo() == item.getTipo()) {
                itemExistente.aumentarCantidad(item.getCantidad());
                return;
            }
        }
        inventario.add(item);
        ordenarInventarioPorTipo();
        return;  
    }

    /*
     * Se encarga de descontar la cantidad de una lista de items del inventario, y si la cantidad del item es 0, este se elimina del inventario.
     * @param Parametro: List<Item>
     * @return void
     */
    public void descontarInventario(List<Item> lista) {
        for (Item materialNecesario : lista) {
            for (int i = 0; i < inventario.size(); i++) {
                Item stock = inventario.get(i);
                if (materialNecesario.getTipo() == stock.getTipo()) {
                    stock.disminuirCantidad(materialNecesario.getCantidad());
                    if (stock.getCantidad() == 0) {
                        inventario.remove(i);
                        i--;
                    }
                }
            }
        }
    }

    /*
     * Se encarga de traspazar los items del inventario del jugador a la bodega de la nave.
     * @param Parametro: vacío
     * @return void
     */
    public void transferirInventario() {
        List<Item> itemsATransferir = new ArrayList<>(inventario);

        if (itemsATransferir.isEmpty()) {
            mensajes = "El inventario está vacío. No hay nada que transferir a la Bodega.";
            return;
        }

        for (Item item : itemsATransferir) {
            nave.agregarItemBodega(item);
        }
        inventario.clear();
        mensajes = "Todos los items han sido transferidos a la Bodega.";
    }

    /*
     * Se encarga de verificar que el jugador cuente con todos los recursos de la lista de items en su inventario.
     * @param Parametro: List<Item>
     * @return boolean
     */
    public boolean comprobarStock(List<Item> lista) {
        boolean flag = false;
        for (Item materialNecesario : lista) {
            flag = false;
            for (Item stock : inventario) {
                if (materialNecesario.getTipo() == stock.getTipo()) {
                    flag = true;
                    if (stock.getCantidad() < materialNecesario.getCantidad()) {
                        return false;
                    }
                    break;
                }
            }
            if (!flag) {
                return false;
            }
        }
        return true;
    }

    /*
     * Se encarga de entregar un booleano que representa si el jugador está en la Nave Exploradora.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean enNaveExploradora() {
        return enNaveExploradora;
    }

    /*
     * Se encarga modificar el atributo "enNaveExploradora" a "false", que representa que el jugador no está en la Nave Exploradora.
     * @param Parametro: vacío
     * @return void
     */
    public void salirNave() {
        enNaveExploradora = false;
    }

    /*
     * Se encarga modificar el atributo "enNaveExploradora" a "true", que representa que el jugador está en la Nave Exploradora.
     * @param Parametro: vacío
     * @return void
     */
    public void entrarNave() {
        enNaveExploradora = true;
    }

    /*
     * Se encarga de entregar el valor del atributo "zonaActual".
     * @param Parametro: vacío
     * @return Zona
     */
    public Zona getZonaActual() {
        return zonaActual;
    }

    /*
     * Se encarga de entregar el valor del atributo "profundidadActual".
     * @param Parametro: vacío
     * @return int
     */ 
    public int getProfundidadActual() {
        return profundidadActual;
    }

    /*
     * Se encarga de modificar el valor del atributo "profundidadActual" por la profundidad entregada por el parámetro.
     * @param Parametro: int
     * @return void
     */
    public void setProfundidadActual(int nuevaProfundidad) {
        this.profundidadActual = nuevaProfundidad;
    }

    /*
     * Se encarga de entregar el objeto NaveExploradora asociado al jugador.
     * @param Parametro: vacío
     * @return NaveExploradora
     */
    public NaveExploradora getNave() {
        return nave;
    }

    /*
     * Se encarga de crear una nueva instancia de RobotExcavador e inicializar su posición y zona actual.
     * @param Parametro: vacío
     * @return void
     */
    public void crearRobotExcabador() {
        robot = new RobotExcavador(profundidadActual, zonaActual);
        RobotExcavador = true;
    }

    /*
     * Se encarga de entregar el objeto RobotExcavador asociado al jugador.
     * @param Parametro: vacío
     * @return RobotExcavador
     */
    public RobotExcavador getRobotExcavador() {
        return robot;
    }

    /*
     * Se encarga de entregar la lista de items del inventario del jugador.
     * @param Parametro: vacío
     * @return List<Item>
     */
    public List<Item> getInventario() {
        return inventario;
    }

    /*
     * Se encarga de entregar un booleano que representa si el jugador posee los Planos de la Nave.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean tienePlanos() {
        return tienePlanos;
    }

    /*
     * Se encarga de modificar el atributo "tienePlanos" a false.
     * @param Parametro: vacío
     * @return void
     */
    public void perderPlanos() {
        tienePlanos = false;
    }

    /*
     * Se encarga de modificar el atributo "tienePlanos" a true.
     * @param Parametro: vacío
     * @return void
     */
    public void setTienePlanos() {
        tienePlanos = true;
    }

    /*
     * Se encarga de entregar un booleano que representa si el jugador posee el Traje Térmico.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean trajeTermico() {
        return trajeTermico;
    }

    /*
     * Se encarga de modificar el atributo "trajeTermico" a true.
     * @param Parametro: vacío
     * @return void
     */
    public void setTrajeTermico() {
        trajeTermico = true;
    }

    /*
     * Se encarga de entregar un booleano que representa si el jugador posee la Mejora de Tanque.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean mejoraTanque() {
        return mejoraTanque;
    }

    /*
     * Se encarga de modificar el atributo "mejoraTanque" a true.
     * @param Parametro: vacío
     * @return void
     */
    public void setMejoraTanque() {
        mejoraTanque = true;
    }

    /*
     * Se encarga de entregar un booleano que representa si el jugador posee el Robot Excavador.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean RobotExcavador() {
        return RobotExcavador;
    }

    /*
     * Se encarga de entregar el objeto Oxigeno asociado al jugador.
     * @param Parametro: vacío
     * @return Oxigeno
     */
    public Oxigeno getTanqueOxigeno() {
        return tanqueOxigeno;
    }

    /*
     * Se encarga de entregar el valor del contador de acciones realizadas en la Nave Estrellada sin traje térmico.
     * @param Parametro: vacío
     * @return int
     */
    public int getAccionNaveEstrellada() {
        return accionNaveEstrellada;
    }

    /*
     * Se encarga de incrementar en 1 el contador de acciones realizadas en la Nave Estrellada sin traje térmico.
     * @param Parametro: vacío
     * @return void
     */
    public void realizarAccionNaveEstrellada() {
        accionNaveEstrellada += 1;
    }

    /*
     * Se encarga de reiniciar el contador de acciones realizadas en la Nave Estrellada a 0.
     * @param Parametro: vacío
     * @return void
     */
    public void reiniciarAccionNaveEstrellada() {
        accionNaveEstrellada = 0;
    }

    /*
     * Se encarga de entregar un booleano que representa si el jugador ha ganado la partida.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean victoria() {
        return victoria;
    }

    /*
     * Se encarga de modificar el atributo "victoria" a true.
     * @param Parametro: vacío
     * @return void
     */
    public void setVictoria() {
        victoria = true;
    }

    /*
     * Se encarga de entregar el objeto Zonas, que contiene todas las instancias de las zonas del juego.
     * @param Parametro: vacío
     * @return Zonas
     */
    public Zonas getZonas() {
        return zonas;
    }

    /*
     * Se encarga de ordenar la lista de items del inventario del jugador por el tipo de item.
     * @param Parametro: vacío
     * @return void
     */
    public void ordenarInventarioPorTipo() {
        Collections.sort(this.inventario);
    }
}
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

    public void setZonaActual(Zona nuevaZona) {
        this.zonaActual = nuevaZona;
    }

    public boolean puedeAcceder(int requerido) {
        int profundidadSoportadaJugador = 999;
        if (trajeTermico && mejoraTanque) {
            return true;
        }
        return requerido <= profundidadSoportadaJugador;
    }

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

    public boolean enNaveExploradora() {
        return enNaveExploradora;
    }

    public void salirNave() {
        enNaveExploradora = false;
    }

    public void entrarNave() {
        enNaveExploradora = true;
    }

    public Zona getZonaActual() {
        return zonaActual;
    }

    public int getProfundidadActual() {
        return profundidadActual;
    }

    public void setProfundidadActual(int nuevaProfundidad) {
        this.profundidadActual = nuevaProfundidad;
    }

    public NaveExploradora getNave() {
        return nave;
    }

    public void crearRobotExcabador() {
        robot = new RobotExcavador(profundidadActual, zonaActual);
        RobotExcavador = true;
    }

    public RobotExcavador getRobotExcavador() {
        return robot;
    }

    public List<Item> getInventario() {
        return inventario;
    }

    public boolean tienePlanos() {
        return tienePlanos;
    }

    public void perderPlanos() {
        tienePlanos = false;
    }

    public void setTienePlanos() {
        tienePlanos = true;
    }

    public boolean trajeTermico() {
        return trajeTermico;
    }

    public void setTrajeTermico() {
        trajeTermico = true;
    }

    public boolean mejoraTanque() {
        return mejoraTanque;
    }

    public void setMejoraTanque() {
        mejoraTanque = true;
    }

    public boolean RobotExcavador() {
        return RobotExcavador;
    }

    public Oxigeno getTanqueOxigeno() {
        return tanqueOxigeno;
    }

    public int getAccionNaveEstrellada() {
        return accionNaveEstrellada;
    }

    public void realizarAccionNaveEstrellada() {
        accionNaveEstrellada += 1;
    }

    public void reiniciarAccionNaveEstrellada() {
        accionNaveEstrellada = 0;
    }

    public boolean victoria() {
        return victoria;
    }

    public void setVictoria() {
        victoria = true;
    }

    public Zonas getZonas() {
        return zonas;
    }

    public void ordenarInventarioPorTipo() {
        Collections.sort(this.inventario);
    }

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
}

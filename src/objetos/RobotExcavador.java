package objetos;

import java.util.ArrayList;
import entorno.*;

public class RobotExcavador extends Vehiculo {
    private int capacidadCarga;
    private int cargaActual;
    private Zona zonaActual;
    private boolean funcionando;

    public RobotExcavador(int profundidad, Zona zona) {
        super(new ArrayList<>(), 0);
        capacidadCarga = 1000;
        cargaActual = 0;
        zonaActual = zona;
        funcionando = true;
        setProfundidadActual(profundidad);
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void aumentarCapacidadCarga() {
        capacidadCarga *= 1.25;
    }

    public int getCargaActual() {
        return cargaActual;
    }

    public void aumentarCarga(int cantidad) {
        cargaActual += cantidad;
    }

    public void vaciarBodega() {
        cargaActual = 0;
    }

    public Zona getZonaActual() {
        return zonaActual;
    }

    public void setZonaActual(Zona nuevaZona) {
        zonaActual = nuevaZona;
    }

    public boolean funcionando() {
        return funcionando;
    }

    public void romper() {
        funcionando = false;
    }

    public void reparar() {
        funcionando = true;
    }
}

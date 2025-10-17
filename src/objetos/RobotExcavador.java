package objetos;

import java.util.ArrayList;
import entorno.*;

public class RobotExcavador extends Vehiculo {
    private int capacidadCarga;
    private int cargaActual;
    private Zona zonaActual;
    private boolean funcionando;

    /*
     * Constructor del Robot Excavador. Inicializa la capacidad de carga, el estado y la posición del robot.
     * @param Parametros: int, Zona
     * @return void
     */
    public RobotExcavador(int profundidad, Zona zona) {
        super(new ArrayList<>(), 0);
        capacidadCarga = 1000;
        cargaActual = 0;
        zonaActual = zona;
        funcionando = true;
        setProfundidadActual(profundidad);
    }

    /*
     * Se encarga de entregar el valor del atributo "capacidadCarga".
     * @param Parametro: vacío
     * @return int
     */
    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    /*
     * Se encarga de aumentar en un 25% la capacidad de carga del robot.
     * @param Parametro: vacío
     * @return void
     */
    public void aumentarCapacidadCarga() {
        capacidadCarga = (int) Math.round(capacidadCarga * 1.25);
    }

    /*
     * Se encarga de entregar el valor del atributo "cargaActual".
     * @param Parametro: vacío
     * @return int
     */
    public int getCargaActual() {
        return cargaActual;
    }

    /*
     * Se encarga de aumentar la carga actual del robot.
     * @param Parametro: int
     * @return void
     */
    public void aumentarCarga(int cantidad) {
        cargaActual += cantidad;
    }

    /*
     * Se encarga de reiniciar el valor de la carga actual a 0.
     * @param Parametro: vacío
     * @return void
     */
    public void vaciarBodega() {
        cargaActual = 0;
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
     * Se encarga de modificar la zona actual del robot.
     * @param Parametro: Zona
     * @return void
     */
    public void setZonaActual(Zona nuevaZona) {
        zonaActual = nuevaZona;
    }

    /*
     * Se encarga de entregar un booleano que representa si el robot está funcionando.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean funcionando() {
        return funcionando;
    }

    /*
     * Se encarga de modificar el atributo "funcionando" a false (el robot se rompe).
     * @param Parametro: vacío
     * @return void
     */
    public void romper() {
        funcionando = false;
    }

    /*
     * Se encarga de modificar el atributo "funcionando" a true (el robot se repara).
     * @param Parametro: vacío
     * @return void
     */
    public void reparar() {
        funcionando = true;
    }
}
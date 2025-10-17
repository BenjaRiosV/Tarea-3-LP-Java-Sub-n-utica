package objetos;

import java.util.ArrayList;
import java.util.List;

public class NaveExploradora extends Vehiculo implements AccesoProfundidad {
    private int profundidadSoportada;
    private ModuloProfundidad moduloProfundidad;
    private boolean moduloInstalado;

    /*
     * Constructor de la Nave Exploradora. Inicializa la profundidad base a 500m y la instancia del Módulo de Profundidad.
     * @param Parametro: vacío
     * @return void
     */
    public NaveExploradora() {
        super(new ArrayList<>(), 0);
        profundidadSoportada = 500;
        moduloProfundidad = new ModuloProfundidad();
        moduloInstalado = false;
    }

    /*
     * Se encarga de verificar si la nave puede acceder a la profundidad requerida por el parámetro.
     * @param Parametro: int
     * @return boolean
     */
    public boolean puedeAcceder(int requerido) {
        return requerido <= profundidadSoportada;
    }

    /*
     * Se encarga de instalar el Módulo de Profundidad, aumentando la profundidad soportada de la nave.
     * @param Parametro: vacío
     * @return void
     */
    public void instalarModuloProfunidad() {
        moduloProfundidad.aumentarProfundidad();
        moduloInstalado = true;
    }

    /*
     * Se encarga de entregar un booleano que representa si el módulo de profundidad está instalado.
     * @param Parametro: vacío
     * @return boolean
     */
    public boolean moduloInstalado() {
        return moduloInstalado;
    }

    /*
     * Se encarga de entregar la profundidad actual de la nave.
     * @param Parametro: vacío
     * @return int
     */
    public int getProfundidadActual() {
        return super.getProfundidadActual();
    }

    /*
     * Se encarga de modificar la profundidad actual de la nave.
     * @param Parametro: int
     * @return void
     */
    public void setProfundidadActual(int nuevaProfundidad) {
        super.setProfundidadActual(nuevaProfundidad);
    }

    /*
     * Se encarga de entregar la profundidad máxima soportada por la nave (500m base, 1500m con módulo).
     * @param Parametro: vacío
     * @return int
     */
    public int getProfundidadSoportada() {
        return profundidadSoportada;
    }

    /*
     * Se encarga de entregar la lista de items que componen la bodega de la nave.
     * @param Parametro: vacío
     * @return List<Item>
     */
    public List<Item> getBodega() {
        return super.getBodega();
    }

    /**
     * Clase interna anidada que representa la mejora de profundidad para la NaveExploradora.
     */
    public class ModuloProfundidad {
        private int profundidadExtra;

        /*
         * Constructor del Módulo de Profundidad. Inicializa la profundidad extra que otorga (1000m).
         * @param Parametro: vacío
         * @return void
         */
        public ModuloProfundidad() {
            profundidadExtra = 1000;
        }

        /*
         * Se encarga de sumar la profundidad extra a la profundidad soportada de la NaveExploradora.
         * @param Parametro: vacío
         * @return void
         */
        public void aumentarProfundidad() {
            NaveExploradora.this.profundidadSoportada += profundidadExtra;
        }

        /*
         * Se encarga de entregar el valor de la profundidad extra que otorga el módulo.
         * @param Parametro: vacío
         * @return int
         */
        public int getProfundidadSoportada() {
            return profundidadExtra;
        }
    }  
}
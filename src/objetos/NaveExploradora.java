package objetos;

import java.util.ArrayList;
import java.util.List;

public class NaveExploradora extends Vehiculo implements AccesoProfundidad {
    private int profundidadSoportada;
    private ModuloProfundidad moduloProfundidad;
    private boolean moduloInstalado;

    public NaveExploradora() {
        super(new ArrayList<>(), 0);
        profundidadSoportada = 500;
        moduloProfundidad = new ModuloProfundidad();
        moduloInstalado = false;
    }

    public boolean puedeAcceder(int requerido) {
        return requerido <= profundidadSoportada;
    }

    public void instalarModuloProfunidad() {
        moduloProfundidad.aumentarProfundidad();
        moduloInstalado = true;
    }

    public boolean moduloInstalado() {
        return moduloInstalado;
    }

    public int getProfundidadActual() {
        return super.getProfundidadActual();
    }

    public void setProfundidadActual(int nuevaProfundidad) {
        super.setProfundidadActual(nuevaProfundidad);
    }

    public int getProfundidadSoportada() {
        return profundidadSoportada;
    }

    public List<Item> getBodega() {
        return super.getBodega();
    }

    public class ModuloProfundidad {
        private int profundidadExtra;

        public ModuloProfundidad() {
            profundidadExtra = 1000;
        }

        public void aumentarProfundidad() {
            NaveExploradora.this.profundidadSoportada += profundidadExtra;
        }

        public int getProfundidadSoportada() {
            return profundidadExtra;
        }
    }  
}

package entorno;

import java.util.EnumSet;
import objetos.ItemTipo;
import player.Jugador;

public abstract class Zona {
    final public String nombre;
    final private int profundidadMin;
    final private int profundidadMax;
    final private EnumSet<ItemTipo> recursos;
    final private int Nmin;
    final private int Nmax;

    public Zona(String nombre, int profundidadMin, int profundidadMax, EnumSet<ItemTipo> recursos, int Nmin, int Nmax) {
        this.nombre = nombre;
        this.profundidadMin = profundidadMin;
        this.profundidadMax = profundidadMax;
        this.recursos = recursos;
        this.Nmin = Nmin;
        this.Nmax = Nmax;
    }

    public void entrar(Jugador jugador) {
        if (jugador.getProfundidadActual() == 0) {
            jugador.setZonaActual(jugador.getZonas().getNaveEstrellada());
        }
        else if (jugador.getProfundidadActual() < 200) {
            jugador.setZonaActual(jugador.getZonas().getZonaArrecife());
        }
        else if (jugador.getProfundidadActual() < 1000) {
            jugador.setZonaActual(jugador.getZonas().getZonaProfunda());
        }
        else {
            jugador.setZonaActual(jugador.getZonas().getZonaVolcanica());
        }
    }

    public abstract void explorar(Jugador jugador);

    public abstract void recursoAleatorio(Jugador jugador);

    public double profundidadNormalizada(int z) {
        int rango = profundidadMax - profundidadMin;
        double divisor = Math.max(1.0, (double)rango);
        double numerador = (double)z - profundidadMin;
        
        return Math.max(0.0, Math.min(1.0, numerador / divisor));
    }

    public abstract double presion(Jugador jugador);

    public int Cexplorar(Jugador jugador) {
        double d = profundidadNormalizada(jugador.getProfundidadActual());
        double presionAplicada = presion(jugador);
        double costoCalculado = 12.0 + (10.0 * d) + presionAplicada;

        return (int) Math.ceil(costoCalculado);
    }

    public int Crecolectar(Jugador jugador) {
        double d = profundidadNormalizada(jugador.getProfundidadActual());
        double presionAplicada = presion(jugador);
        double costoCalculado = 10.0 + (6.0 * d) + presionAplicada;
        
        return (int) Math.ceil(costoCalculado);
    }

    public int Cmover(Jugador jugador, int desplazamiento) {
        double d = profundidadNormalizada(jugador.getProfundidadActual());
        double unidadesDeMovimiento = Math.abs((double)desplazamiento) / 50.0;
        double costoCalculado = (3.0 + 3.0 * d) * unidadesDeMovimiento;

        return (int) Math.ceil(costoCalculado);
    }

    public int unidadesObtenidas(int z) {
        double d = profundidadNormalizada(z);
        double valorAproximar = (double)Nmin + ((double)Nmax - Nmin) * d;
        int cantidadCalculada = (int) Math.floor(valorAproximar);

        return Math.max(1, cantidadCalculada);
    }

    public String getNombre() {
        return nombre;
    }

    public int getProfundidadMin() {
        return profundidadMin;
    }

    public int getProfundidadMax() {
        return profundidadMax;
    }

    public int getNmin() {
        return Nmin;
    }

    public int getNmax() {
        return Nmax;
    }

    public EnumSet<ItemTipo> getRecursos() {
        return recursos;
    }
}

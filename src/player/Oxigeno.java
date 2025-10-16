package player;

public class Oxigeno {
    private int oxigenoRestante;
    private int capacidadMaxima;

    public Oxigeno() {
        oxigenoRestante = 60;
        capacidadMaxima = 60;
    }

    public void consumirO2(int unidades) {
        oxigenoRestante -= unidades;
    }

    public void recargarCompleto() {
        oxigenoRestante = capacidadMaxima;
    }

    public void vaciar() {
        oxigenoRestante = 0;
    }

    public void mejorarCapacidad() {
        capacidadMaxima += 30;
        oxigenoRestante = capacidadMaxima;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getOxigenoRestante() {
        return oxigenoRestante;
    }

    public boolean isEmpty() {
        return oxigenoRestante <= 0;
    }
}

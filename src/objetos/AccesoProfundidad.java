package objetos;

public interface AccesoProfundidad {

    /*
     * Se encarga de verificar si la entidad (Jugador o Nave) puede acceder a la profundidad requerida.
     * @param Parametro: int
     * @return boolean
     */
    public boolean puedeAcceder(int requerido);
}
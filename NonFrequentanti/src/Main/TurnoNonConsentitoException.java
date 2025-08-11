package Main;

/**
 * Eccezione lanciata quando un giocatore deve saltare il turno
 */
public class TurnoNonConsentitoException extends Exception{
    /**
     * Crea un eccezione con il messaggio specificato
     * @param messaggio messaggio di errore
     */
    public TurnoNonConsentitoException(String messaggio){
        super(messaggio);
    }
}

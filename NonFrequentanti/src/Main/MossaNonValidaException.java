package Main;

/**
 * Eccezione lanciata quando un giocatore tenta di effettuare una mossa
 * non valida, ad esempio andando fuori adl tabellone
 */
public class MossaNonValidaException extends Exception{
    /**
     * Crea una una nuova eccezione con il messaggio specificato
     * @param messaggio messaggio di errore
     */
    public MossaNonValidaException(String messaggio){
        super(messaggio);
    }
}

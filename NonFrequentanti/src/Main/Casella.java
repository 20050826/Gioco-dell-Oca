package Main;

/**
 * Casella astratta che rappresenta una casella del tabellone.
 * Ogni casella ha una posizione e può applicare un effetto
 * al giocatore che vi capita sopra
 */
public abstract class Casella {
    protected int posizione;

    public Casella(int posizione){
        this.posizione = posizione;
    }

    /**
     * Restituisce la posizione della casella
     * @return posizione sul tabellone
     */
    public int getPosizione() {
        return posizione;
    }

    /**
     * Applica l'effetto della casella al giocatore
     * @param giocatore giocatore che si trova sulla casella
     * @param partita partita corrente
     */
    public abstract void effetto(Giocatore giocatore, Partita partita);
}

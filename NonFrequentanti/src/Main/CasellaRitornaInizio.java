package Main;

/**
 * Casella speciale che riporta il giocatore alla casella iniziale (0)
 */
public class CasellaRitornaInizio extends Casella {
    public CasellaRitornaInizio(int posizione){
        super(posizione);
    }

    @Override
    public void effetto(Giocatore giocatore, Partita partita) {
        giocatore.salta(0);
    }
}

package Main;

/**
 * Casella senza effetti speciali.
 * Il giocatore che vi capita sopra non subisce modifiche
 */
public class CasellaNormale extends Casella {
    public CasellaNormale(int posizione){
        super(posizione);
    }

    @Override
    public void effetto(Giocatore giocatore, Partita partita){
        //nessun effetto
    }
}

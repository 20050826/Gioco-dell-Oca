package Main;

/**
 * Casella speciale che obbliga il giocatore
 * a saltare un certo numero di turni
 */
public class CasellaPausa extends Casella {
    private int turniDaSaltare;

    public CasellaPausa(int posizione, int turniDaSaltare){
        super(posizione);
        this.turniDaSaltare = turniDaSaltare;
    }

    @Override
    public void effetto(Giocatore giocatore, Partita partita) {
        giocatore.setTurniDaSaltare(turniDaSaltare);
    }
}

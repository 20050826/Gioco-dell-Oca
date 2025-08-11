package Main;

/**
 * Casella speciale che sposta il giocatore
 * di un certo numero di posizioni avanti o indietro
 */
public class CasellaSalto extends Casella {
    private int spostamento;

    public CasellaSalto(int posizione, int spostamento){
        super(posizione);
        this.spostamento = spostamento;
    }

    @Override
    public void effetto(Giocatore giocatore, Partita partita) {
        int newPosizione = giocatore.getPosizione() + spostamento;
        if (newPosizione < 0){
            newPosizione=0;
        }
        if (newPosizione >= partita.getTabellone().dimensione() - 1){
           newPosizione = partita.getTabellone().dimensione() - 1;
        }
        giocatore.salta(newPosizione);
    }
}

package Main;

/**
 * Casella che fa retrocedere il giocatore di un certo numero di passi
 */
public class CasellaIndietro extends Casella {
    private int passiIndietro;

    public CasellaIndietro(int posizione, int passiIndietro){
        super(posizione);
        this.passiIndietro = passiIndietro;
    }

    @Override
    public void effetto(Giocatore giocatore, Partita partita){
        int nuovaPosizione = giocatore.getPosizione() - passiIndietro;
        if (nuovaPosizione < 0) nuovaPosizione=0;
        giocatore.salta(nuovaPosizione);
    }
}

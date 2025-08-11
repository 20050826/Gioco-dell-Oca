package Main;

/**
 * Casella che raddoppia il tiro del dado e fa avanzare il gioactore
 */
public class CasellaRaddoppia extends Casella {
    public CasellaRaddoppia(int posizione){
        super(posizione);
    }

    @Override
    public void effetto(Giocatore giocatore, Partita partita) {
        int tiroExtra = partita.getDado().lancia();
        int avanzamento = tiroExtra * 2;
        int nuovaPosizione = giocatore.getPosizione() + avanzamento;

        if (nuovaPosizione >= partita.getTabellone().dimensione()){
            nuovaPosizione = partita.getTabellone().dimensione() - 1;
        }

        giocatore.salta(nuovaPosizione);
    }
}

package Main;

/**
 * Rappresenta un giocatere del gioco dell'oca.
 * tiene traccia del nome, della posizione sul tabellone e dei turni da saltare
 */
public class Giocatore {
    private String nome;
    private int posizione;
    private int turniDaSaltare;

    public Giocatore(String nome){
        this.nome = nome;
        this.posizione = 0;
        this.turniDaSaltare = 0;
    }

    /**
     * restituisce il nome del giocatore
     * @return nome del giocatore
     */
    public String getNome(){
        return nome;
    }

    /**
     * Restituisce la posizione corrente del giocatore
     * @return posizione sul tabellone
     */
    public int getPosizione(){
        return posizione;
    }

    /**
     * saltaTurno ritorna true se il giocatore deve ancora saltare un turno
     * @return true se deve saltare, false altrimenti
     */
    public boolean saltaTurno(){
        return turniDaSaltare > 0;
    }

    /**
     * decTurniDaSaltare decrementa di 1 i turni da saltare
     */
    public void decTurniDaSaltare(){
        if (turniDaSaltare > 0 ){
            turniDaSaltare --;
        }
    }

    /**
     * setTurniDaSaltare imposta quanti turni il giocatore deve saltare
     * @param turni
     */
    public void setTurniDaSaltare(int turni){
        this.turniDaSaltare = turni;
    }

    /**
     * muove il giocatore di un certo numero di passi
     * @param passi numero di passi
     * @throws MossaNonValidaException se la nuova posizione è negativa
     */
    public void muovi(int passi) throws MossaNonValidaException {
        if (posizione + passi < 0){
            throw new MossaNonValidaException("Il movimento porta fuori dal tabellone!!");
        }
        this.posizione +=passi;
    }

    /**
     * salta porta il giocatore a una nuova posizione
     * @param nuovaPosizione posizione da impostare
     */

    public void salta(int nuovaPosizione){
        this.posizione = nuovaPosizione;
    }

}

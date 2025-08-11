package Main;

import Main.*;

import java.util.List;

/**
 * Gestisce lo stato e il flusso di una partita del Gioco dell'Oca
 */
public class Partita {
    private List<Giocatore> giocatori;
    private Tabellone tabellone;
    private Dado dado;
    private int turnoCorrente;
    private boolean finita;

    /**
     * Crea una nuova partita
     * @param giocatori lista dei giocatori
     * @param tabellone tabellone di gioco
     */

    public Partita(List<Giocatore> giocatori, Tabellone tabellone){
        this.giocatori = giocatori;
        this.tabellone = tabellone;
        this.dado = new Dado();
        this.turnoCorrente=0;
        this.finita = false;
    }

    /**
     * Restituisce il giocatore corrente
     * @return giocatore di turno
     */
    public Giocatore getGiocatoreCorrente(){
        return giocatori.get(turnoCorrente);
    }

    /**
     * Indica se la partita è terminata
     * @return true se finita, false altrimenti
     */
    public boolean isFinita(){
        return finita;
    }

    /**
     * Restituisce il vincitore se preente
     * @return giocatore vincente o null
     */
    public Giocatore getVincitore(){
        if(!finita) return null;
        for (Giocatore g: giocatori){
            if (g.getPosizione() == tabellone.dimensione()-1){
                return g;
            }
        }
        return null;
    }

    /**
     * Gioca un turno della partita
     * @throws MossaNonValidaException      se la mossa è invaida
     * @throws TurnoNonConsentitoException  se il giocatore deve saltare il turno
     */
    public void giocaTurno() throws MossaNonValidaException, TurnoNonConsentitoException{
        Giocatore g = getGiocatoreCorrente();

        if (g.saltaTurno()){
            g.decTurniDaSaltare();
            throw new TurnoNonConsentitoException(g.getNome()+ " deve saltare il turno");
        }

        int tiro = dado.lancia();

        g.muovi(tiro);

        if (g.getPosizione() >= tabellone.dimensione()){
            g.salta(tabellone.dimensione() - 1);
            finita = true;
            return;
        }

        Casella casellaAttuale = tabellone.getCasella(g.getPosizione());
        casellaAttuale.effetto(g, this);

        if(g.getPosizione() == tabellone.dimensione()-1){
            finita = true;
            return;
        }

        passaTurno();
    }

    /**
     * passa il turno al giocatore successivo
     */
    public void passaTurno(){
        turnoCorrente = (turnoCorrente+1)%giocatori.size();
    }

    /**
     * Restituisce la lista dei giocatori
     * @return giocatori
     */
    public List<Giocatore> getGiocatori(){
        return giocatori;
    }

    /**
     * Restituisce il tabellone
     * @return tabellone
     */
    public Tabellone getTabellone(){
        return tabellone;
    }

    /**
     * Restituisce il dado
     * @return dado
     */
    public Dado getDado(){
        return dado;
    }
}

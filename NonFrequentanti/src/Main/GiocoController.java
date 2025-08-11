package Main;

import java.util.List;

/**
 * Controller del Gioco dell'Oca.
 * Gestisce il flusso della partita, coordinando il modello (Partita)
 * e la vista (GiocoView)
 */
public class GiocoController {
    private Partita partita;
    private GiocoView view;

    public GiocoController(List<Giocatore> giocatori, Tabellone tabellone, GiocoView view){
        this.partita = new Partita(giocatori, tabellone);
        this.view = view;
    }

    /**
     * Avvia la partita e gestisce i turni fino alla fine
     */
    public void avviaGioco(){
        view.mostraMessaggio("=== Inizio Gioco dell'Oca");

        while(!partita.isFinita()){
            view.mostraStatoPartita(partita);
            view.attendiInput("Premi INVIO per titare il dado...");

            try{
                partita.giocaTurno();
            } catch (TurnoNonConsentitoException e){
                view.mostraMessaggio(e.getMessage());
                partita.passaTurno();
            } catch (MossaNonValidaException e){
                view.mostraMessaggio(e.getMessage());
            }
        }

        Giocatore vincitore = partita.getVincitore();
        if (vincitore != null){
            view.mostraMessaggio(vincitore.getNome()+" ha vinto la partita!!!");
        }
    }
}

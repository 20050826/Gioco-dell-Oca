package Main;

import java.util.ArrayList;
import java.util.List;

/**
 * Rappresenta il tabellone del Gioco dell'Oca,
 * composto da un insieme di caselle
 */
public class Tabellone {
    private List<Casella> caselle;

    /**
     * crea un tabellone standard con 64 caselle normali
     */
    public Tabellone(){
        caselle = new ArrayList<>();
        for (int i=0; i<=63;i++){
            caselle.add(new CasellaNormale(i));
        }
    }

    /**
     * Sostituisce una casella alla posizione indicata
     * @param posizione indice della casella
     * @param casella nuova casella
     */
    public void setCaselle(int posizione, Casella casella){
        caselle.set(posizione,casella);
    }

    /**
     * Restituisce la casella in una data posizione
     * @param posizione indice della casella
     * @return ogetto Casella
     */
    public Casella getCasella(int posizione){
        if (posizione >= caselle.size()){
            return caselle.getLast();
        }
        return caselle.get(posizione);
    }

    /**
     * Restituisce il numero totale di caselle del tabellone
     * @return dimensione del tabellone
     */
    public int dimensione(){
        return caselle.size();
    }
}

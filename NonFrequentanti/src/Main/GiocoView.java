package Main;

import java.util.Scanner;

/**
 * Classe responsabile dell'interfaccia testuale del Gioco dell'Oca.
 * Mostra messaggi e stato della partita, e riceve input dall'utente
 */
public class GiocoView {
    private Scanner scanner;

    public GiocoView(){
        this.scanner = new Scanner(System.in);
    }

    /**
     * Mostra un messaggio all'utente
     * @param messaggio testo da moostrare
     */
    public void mostraMessaggio(String messaggio){
        System.out.println(messaggio);
    }

    /**
     * Mostra lo stato attuale della partita
     * @param partita partita da mostrare
     */
    public void mostraStatoPartita(Partita partita){
        System.out.println("\n--- Stato della partita ---");
        for (Giocatore g : partita.getGiocatori()){
            System.out.println(g.getNome()+ " è alla posizione "+g.getPosizione());
        }

        System.out.println("-----------------------------\n");
    }

    /**
     * Attende un input dall'utente per proseguire
     * @param s messaggio da mostrare prima dell'attesa
     */
    public void attendiInput(String s) {
        System.out.println(s);
        scanner.nextLine();
    }
}

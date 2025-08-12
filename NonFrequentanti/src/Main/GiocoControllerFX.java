package Main;

import Main.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.Arrays;

public class GiocoControllerFX {
    @FXML
    private Label labelStato;
    public TextArea areaMessaggi;
    @FXML
    private Button btnLancia;

    private Partita partita;

    @FXML
    public void initialize(){
        //Creiamo i giocatori e il tabellone
        Giocatore g1 = new Giocatore("Alice");
        Giocatore g2 = new Giocatore("Bob");
        Tabellone tabellone = new Tabellone();
        partita = new Partita(Arrays.asList(g1, g2), tabellone);

        aggiornaStato();
        scriviMessaggio("Partita iniziata!");
    }

    @FXML
    private void onLanciaDado(){
        try{
            partita.giocaTurno();
            aggiornaStato();
        } catch (TurnoNonConsentitoException | MossaNonValidaException e){
            scriviMessaggio(e.getMessage());
        }

        if (partita.isFinita()){
            Giocatore vincitore = partita.getVincitore();
            if (vincitore != null){
                scriviMessaggio(vincitore.getNome()+" ha vinto!");
                btnLancia.setDisable(true);
            }
        }
    }

    private void aggiornaStato(){
        StringBuilder sb = new StringBuilder();
        for (Giocatore g: partita.getGiocatori()){
            sb.append(g.getNome()).append(" -> Casella ").append(g.getPosizione()).append("\n");
        }
        labelStato.setText(sb.toString());
    }

    private void scriviMessaggio(String testo){
        areaMessaggi.appendText(testo + "\n");
    }
}

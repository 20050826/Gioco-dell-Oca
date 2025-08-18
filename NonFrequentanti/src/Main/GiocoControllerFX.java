package Main;

import Main.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GiocoControllerFX {
    @FXML
    private GridPane boardGrid;
    @FXML
    private Label turnoLabel;
    @FXML
    private Label dadoLabel;
    @FXML
    private TextArea logArea;
    @FXML
    private Button btnLancia;

    private Partita partita;
    private List<Circle> pedine = new ArrayList<>();

    @FXML
    void onIniziamo(){
        logArea.appendText("Benvenuti al Gioco dell'Oca!\n");

        partita = new Partita(Arrays.asList(new Giocatore("Rosso"),new Giocatore("Blu")));

        boardGrid.setPrefSize(450, 300);
        disegnaTabellone();
        creaPedine(partita.getGiocatori().size());
        aggiornaStato();
    }

    private void creaPedine(int numGiocatori){
        Color[] colori = {Color.RED, Color.GREEN, Color.PINK};

        for (int i=0; i<numGiocatori; i++){
            Circle pedina = new Circle(10);
            pedina.setFill(colori[i % colori.length]);
            pedine.add(pedina);

            boardGrid.add(pedina, 0, 0);
        }
    }

    @FXML
    private void onLanciaDado() throws MossaNonValidaException {
        try {
            Giocatore g = partita.getGiocatoreCorrente();

            int tiro = partita.getDado().lancia();
            dadoLabel.setText("Dado: " + tiro);
            log(g.getNome() + "tira" + tiro);

            g.muovi(tiro);

            partita.getTabellone().getCasella(g.getPosizione()).effetto(g, partita);

            aggiornaPedine();
            aggiornaStato();

            if (partita.isFinita()) {
                log(g.getNome() + " ha vinto!");
                btnLancia.setDisable(true);
            } else {
                partita.passaTurno();
            }
        } catch (MossaNonValidaException e){
            log("Errore: " + e.getMessage());
        }
    }

    private void aggiornaStato(){
        Giocatore g = partita.getGiocatoreCorrente();
        turnoLabel.setText("Turno: "+g.getNome());
    }

    private void aggiornaPedine(){

        for (int i=0; i<pedine.size();i++){
            Giocatore g = partita.getGiocatori().get(i);
            Circle pedina = pedine.get(i);

            int pos = g.getPosizione();
            int col = pos%9;
            int row = pos / 9;

            boardGrid.getChildren().remove(pedina);
            boardGrid.add(pedina, col, row);
        }
    }

    private void log(String msg){
        logArea.appendText(msg + "\n");
    }

    private void disegnaTabellone(){

        boardGrid.getChildren().clear();

        int cols = 9;
        int rows = (partita.getTabellone().dimensione() / cols) + 1;

        for (int i=0; i<partita.getTabellone().dimensione(); i++){
            int col = i%cols;
            int row = i/cols;

            Pane cella = new Pane();
            cella.setPrefSize(50, 50);

            Casella c = partita.getTabellone().getCasella(i);
            if (c instanceof CasellaPausa){
                cella.setStyle("-fx-background-color: yellow; -fx-border-color: black");
            } else if (c instanceof CasellaIndietro) {
                cella.setStyle("-fx-background-color: red; -fx-border-color: black");
            } else if (c instanceof CasellaSalto) {
                cella.setStyle("-fx-background-color: lightblue; -fx-border-color: black");
            } else{
                cella.setStyle("-fx-background-color: white; -fx-border-color: black");
            }

            boardGrid.add(cella, col, row);
        }
    }
}


package Main;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.event.ActionEvent;
import java.io.IOException;

public class StartControllerFX {
    @FXML
    private void onStartClicked(ActionEvent event) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/resources/gioco.fxml"));
        Parent root = loader.load();

        GiocoControllerFX controllerFX= loader.getController();
        controllerFX.onIniziamo();

        Scene giocoScene = new Scene(root);

        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(giocoScene);
        stage.setTitle("Gioco dell'Oca");
        stage.show();
    }
}

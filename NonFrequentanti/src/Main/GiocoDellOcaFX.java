package Main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GiocoDellOcaFX extends Application {


    @Override
    public void start(Stage stage) throws Exception{
        FXMLLoader loader = new FXMLLoader(GiocoDellOcaFX.class.getResource("/start.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Gioco dell'Oca");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}

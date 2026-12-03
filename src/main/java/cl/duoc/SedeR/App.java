package cl.duoc.SedeR;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import static javafx.application.Application.launch;
import javafx.scene.Group;
import javafx.scene.paint.Color;

public class App extends Application{
        public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/cl.duoc.SedeR-v.1.0.view/vista-principal.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("SedeR");
        stage.setScene(scene);
        stage.show();
    }
}

package cl.duoc.SedeR.controladora;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.fxml.FXML;

public class controladora {
        @FXML
        private Button btnInicio;

        @FXML
        private Button btnEquipos;

        @FXML
        private Button btnModificar;

        @FXML
        private Button btnComponentes;

        @FXML
        private Button btnSalir;

        @FXML
        private StackPane panelContenido;

        @FXML
        private void salir() {
            Platform.exit();
        }
    }
}

package cl.duoc.SedeR.controladora;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class MainControladora {

    @FXML private Label lblhora;
    @FXML private Button btnInicio;
    @FXML private Button btnEquipos;
    @FXML private Button btnModificar;
    @FXML private Button btnComponentes;
    @FXML private Button btnSalir;
    @FXML private Label lblTitulo;
    @FXML private Label lblSubTitulo;
    @FXML private Label lblEnElTaller;
    @FXML private Label lblsistema;
    @FXML private Label lblContinuar;
    @FXML private void initialize(){
        lblhora.setText(LocalTime.now().format(
                DateTimeFormatter.ofPattern("HH:mm:ss")
        ));
    }


}
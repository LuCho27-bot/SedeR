import cl.duoc.SedeR.App;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MainControladora {
    private static final String Vistas = "/cl.duoc.SedeR-v.1.0.view/";
    private static final String VistaInicio= "vista-principal.fxml";
    private static final String VistaEquipos = "vista-tabla1.fxml";
    private static final String VistaComponentes = "vista-tabla2.fxml";


    @FXML
    private void irInicio(ActionEvent evento) {
        cambiarVista(VistaInicio, evento);
    }

    @FXML
    private void irEquipos(ActionEvent evento) {
        cambiarVista(VistaEquipos, evento);
    }

    @FXML
    private void irModificar(ActionEvent evento) {
        cambiarVista(VistaEquipos, evento);
    }

    @FXML
    private void irComponentes(ActionEvent evento) {
        cambiarVista(VistaComponentes, evento);
    }

    @FXML
    private void salir() {
        Platform.exit();
    }
    private void cambiarVista(String nombreFXML, ActionEvent evento) {
        try {
            URL recurso = App.class.getResource(Vistas + nombreFXML);

            if (recurso == null) {
                mostrarError("No se encontró la vista: " + nombreFXML);
                return;
            }

            Parent raiz = FXMLLoader.load(recurso);
            Node origen = (Node) evento.getSource();
            Scene escenaActual = origen.getScene();
            Stage ventana = (Stage) escenaActual.getWindow();

            double ancho = escenaActual.getWidth() > 0 ? escenaActual.getWidth() : 1280;
            double alto = escenaActual.getHeight() > 0 ? escenaActual.getHeight() : 720;

            ventana.setScene(new Scene(raiz, ancho, alto));
        } catch (IOException | ClassCastException ex) {
            ex.printStackTrace();
            mostrarError("No se pudo abrir " + nombreFXML + ".\n" + ex.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error de navegación");
        alerta.setHeaderText("SedeR no pudo abrir la vista");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}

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
    @FXML private void initialize(){;
    }

void main() {
}



package cl.duoc.SedeR.controladora;

import cl.duoc.SedeR.App;
import cl.duoc.SedeR.modelo.Equipos;
import cl.duoc.SedeR.modelo.Repuestos;
import cl.duoc.SedeR.servicio.GestionServicioTecnico;
import javafx.application.Platform;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;

public class MainControladora {

    private static final String Vistas = "/cl.duoc.SedeR-v.1.0.view/";
    private static final String VistaInicio = "vista-principal.fxml";
    private static final String VistaEquipos = "vista-tabla1.fxml";
    private static final String VistaComponentes = "vista-tabla2.fxml";

    private static final GestionServicioTecnico Serv = new GestionServicioTecnico();

    @FXML private TableView<Equipos> tblEquipos;
    @FXML private TableColumn<Equipos, Integer> clmCodigoEquipo;
    @FXML private TableColumn<Equipos, String> clmModelo;
    @FXML private TableColumn<Equipos, Integer> clmRam;
    @FXML private TableColumn<Equipos, Integer> clmDiscoDuro;
    @FXML private TableColumn<Equipos, String> clmTipoDisco;
    @FXML private TableColumn<Equipos, String> clmCpu;
    @FXML private TableColumn<Equipos, String> clmGpu;
    @FXML private TableColumn<Equipos, String> clmFalla;
    @FXML private TableColumn<Equipos, String> clmEstado;

    @FXML private TableView<Repuestos> tblRepuestos;
    @FXML private TableColumn<Repuestos, Integer> clmCodigoRepuesto;
    @FXML private TableColumn<Repuestos, String> clmNombreRepuesto;
    @FXML private TableColumn<Repuestos, String> clmMarcaRepuesto;
    @FXML private TableColumn<Repuestos, Integer> clmStockRepuesto;
    @FXML private TableColumn<Repuestos, Integer> clmValorRepuesto;

    @FXML
    private void initialize() {
        if (tblEquipos != null) {
            configurarTablaEquipos();
        }
        if (tblRepuestos != null) {
            configurarTablaRepuestos();
        }
    }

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
        if (tblEquipos != null) {
            modificarEquipoSeleccionado();
        }else if (tblRepuestos != null) {
            modificarRepuestoSeleccionado();
        }else {
            cambiarVista(VistaEquipos, evento);
        }
    }

    @FXML
    private void irComponentes(ActionEvent evento) {
        cambiarVista(VistaComponentes, evento);
    }

    @FXML
    private void salir() {
        Platform.exit();
    }

    private void configurarTablaEquipos() {
        clmCodigoEquipo.setCellValueFactory(new PropertyValueFactory<>("codigoEquipo"));
        clmModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        clmRam.setCellValueFactory(new PropertyValueFactory<>("ram"));
        clmDiscoDuro.setCellValueFactory(new PropertyValueFactory<>("discoDuro"));
        clmTipoDisco.setCellValueFactory(new PropertyValueFactory<>("tipoDisco"));
        clmCpu.setCellValueFactory(new PropertyValueFactory<>("cpu"));
        clmGpu.setCellValueFactory(new PropertyValueFactory<>("gpu"));
        clmFalla.setCellValueFactory(new PropertyValueFactory<>("falla"));
        clmEstado.setCellValueFactory(celda -> new ReadOnlyStringWrapper(
                celda.getValue().isEstado() ? "Reparado" : "En reparación"));
        recargarEquipos();
    }

    private void configurarTablaRepuestos() {
        clmCodigoRepuesto.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        clmNombreRepuesto.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        clmMarcaRepuesto.setCellValueFactory(new PropertyValueFactory<>("marca"));
        clmStockRepuesto.setCellValueFactory(new PropertyValueFactory<>("stock"));
        clmValorRepuesto.setCellValueFactory(new PropertyValueFactory<>("valor"));
        tblRepuestos.setItems(FXCollections.observableArrayList(Serv.obtenerRepuesto()));
    }

    private void recargarEquipos() {
        tblEquipos.setItems(FXCollections.observableArrayList(Serv.obtenerEquipo()));
    }

    private void modificarEquipoSeleccionado() {
        Equipos seleccionado = tblEquipos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Modificar equipo",
                    "Selecciona un equipo de la tabla y vuelve a presionar Modificar.");
            return;
        }

        TextField txtModelo = new TextField(seleccionado.getModelo());
        TextField txtRam = new TextField(String.valueOf(seleccionado.getRam()));
        TextField txtFalla = new TextField(seleccionado.getFalla());
        CheckBox chkReparado = new CheckBox("Reparado");
        chkReparado.setSelected(seleccionado.isEstado());

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setPadding(new Insets(20));
        formulario.add(new Label("Modelo:"), 0, 0);
        formulario.add(txtModelo, 1, 0);
        formulario.add(new Label("RAM:"), 0, 1);
        formulario.add(txtRam, 1, 1);
        formulario.add(new Label("Defecto:"), 0, 2);
        formulario.add(txtFalla, 1, 2);
        formulario.add(new Label("Estado:"), 0, 3);
        formulario.add(chkReparado, 1, 3);

        Dialog<ButtonType> dialogo = new Dialog<>();
        dialogo.setTitle("Modificar equipo");
        dialogo.setHeaderText("Equipo " + seleccionado.getCodigoEquipo());
        dialogo.getDialogPane().setContent(formulario);
        dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        Optional<ButtonType> respuesta = dialogo.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }

        int ram;
        try {
            ram = Integer.parseInt(txtRam.getText().trim());
            if (ram <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido",
                    "La RAM debe ser un número entero mayor que 0.");
            return;
        }

        Equipos editado = new Equipos(
                seleccionado.getNombre(), seleccionado.getMarca(), txtModelo.getText().trim(),
                seleccionado.getCodigoEquipo(), ram, seleccionado.getTipoDisco(),
                seleccionado.getDiscoDuro(), seleccionado.getCpu(), seleccionado.getGpu(),
                txtFalla.getText().trim(), chkReparado.isSelected());

        if (Serv.modificarEquipo(editado)) {
            recargarEquipos();
        } else {
            mostrarAlerta(Alert.AlertType.ERROR, "Modificar equipo", "No se pudo modificar el equipo.");
        }
    }

    private void  modificarRepuestoSeleccionado() {
        Repuestos seleccionado = tblRepuestos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                mostrarAlerta(Alert.AlertType.INFORMATION,
                        "Modificar repuesto",
                        "Selecciona un repuesto de la tabla y vuelve a presionar Modificar.");
                return;
            }
            TextField txtNombre = new TextField(seleccionado.getNombre());
            TextField txtMarca = new TextField(seleccionado.getMarca());
            TextField txtStock = new TextField(String.valueOf(seleccionado.getStock()));
            TextField txtValor = new TextField(String.valueOf(seleccionado.getValor()));

            GridPane formulario = new GridPane();
            formulario.setHgap(10);
            formulario.setVgap(10);
            formulario.setPadding(new Insets(20));

            formulario.add(new Label("Nombre:"), 0, 0);
            formulario.add(txtNombre, 1, 0);
            formulario.add(new Label("Marca:"), 0, 1);
            formulario.add(txtMarca, 1, 1);
            formulario.add(new Label("Stock:"), 0, 2);
            formulario.add(txtStock, 1, 2);
            formulario.add(new Label("Valor:"), 0, 3);
            formulario.add(txtValor, 1, 3);

            Dialog<ButtonType> dialogo = new Dialog<>();
            dialogo.setTitle("Modificar Repuesto");
            dialogo.getDialogPane().setContent(formulario);
            dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            Optional<ButtonType> respuesta = dialogo.showAndWait();
            if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
                return;
            }

            try{
                int stock = Integer.parseInt(txtStock.getText().trim());
                int valor = Integer.parseInt(txtValor.getText().trim());
                if (stock <0 || valor < 0) {
                    throw new NumberFormatException();
                }
                Repuestos editado = new Repuestos(
                        txtNombre.getText().trim(),
                        txtMarca.getText().trim(),
                        seleccionado.getCodigo(),
                        stock,
                        valor
                );
                if (Serv.modificarRepuesto(seleccionado.getCodigo(),editado)){
                    configurarTablaRepuestos();
                }else{
                    mostrarAlerta(Alert.AlertType.ERROR,
                            "Modificar Repuesto",
                            "No se pueddo modificar el repuesto");
                }
            }catch(NumberFormatException ex){
                mostrarAlerta(Alert.AlertType.ERROR,
                        "Dato invalido",
                        "El stock y el valor deben ser enteros no negativos");
        }
    }

    @FXML
    private void agregarEquipo(){
        TextField txtNombre = new TextField();
        TextField txtMarca = new TextField();
        TextField txtModelo = new TextField();
        TextField txtCodigo = new TextField();
        TextField txtRam =  new TextField();
        TextField txtTipoDisco = new TextField();
        TextField txtDiscoDuro = new TextField();
        TextField txtCpu = new TextField();
        TextField txtGpu = new TextField();
        TextField txtFalla = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setPadding(new Insets(20));

        formulario.addRow(0,new Label("Nombre:"),txtNombre);
        formulario.addRow(1,new Label("Marca"),txtMarca);
        formulario.addRow(2,new Label("modelo"),txtModelo);
        formulario.addRow(3,new Label("Codigo"),txtCodigo);
        formulario.addRow(4,new Label("RAM"),txtRam);
        formulario.addRow(5,new Label("Tipo Disco: "),txtTipoDisco);
        formulario.addRow(6,new Label("Disco Duro"),txtDiscoDuro);
        formulario.addRow(7,new Label("CPU"),txtCpu);
        formulario.addRow(8,new Label("GPU"),txtGpu);
        formulario.addRow(9,new Label("Falla"),txtFalla);

        Dialog<ButtonType> dialogo = new Dialog<>();
        dialogo.setTitle("Agregar Equipo");
        dialogo.getDialogPane().setContent(formulario);
        dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        Optional<ButtonType> respuesta = dialogo.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }
        try {
            int codigo = Integer.parseInt(txtCodigo.getText().trim());
            int ram = Integer.parseInt(txtRam.getText().trim());
            int disco = Integer.parseInt(txtDiscoDuro.getText().trim());

            if(codigo <= 0 || ram <= 0 || disco <= 0){
                throw new NumberFormatException();
            }

            Equipos nuevo = new Equipos(
                    txtNombre.getText().trim(),
                    txtMarca.getText().trim(),
                    txtModelo.getText().trim(),
                    codigo,
                    ram,
                    txtTipoDisco.getText().trim(),
                    disco,
                    txtCpu.getText().trim(),
                    txtGpu.getText().trim(),
                    txtFalla.getText().trim(),
                    false
            );
            Serv.agregarEquipos(nuevo);

            if (tblEquipos != null) {
                recargarEquipos();
            }

        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR,
                    "Dato inválido",
                    "Código, RAM y disco deben ser enteros positivos.");
        }

    }

    @FXML
    private void eliminarSeleccionado() {

        if (tblEquipos != null) {

            Equipos equipo = tblEquipos.getSelectionModel().getSelectedItem();

            if (equipo == null) {
                mostrarAlerta(Alert.AlertType.INFORMATION,
                        "Eliminar equipo",
                        "Selecciona un equipo.");
                return;
            }

            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Eliminar equipo");
            alerta.setContentText("¿Deseas eliminar este equipo?");

            if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                Serv.eliminarEquipo(equipo.getCodigoEquipo());
                recargarEquipos();
            }

        } else if (tblRepuestos != null) {

            Repuestos repuesto = tblRepuestos.getSelectionModel().getSelectedItem();

            if (repuesto == null) {
                mostrarAlerta(Alert.AlertType.INFORMATION,
                        "Eliminar repuesto",
                        "Selecciona un repuesto.");
                return;
            }

            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Eliminar repuesto");
            alerta.setContentText("¿Deseas eliminar este repuesto?");

            if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                Serv.eliminarRepuesto(repuesto.getCodigo());
                configurarTablaRepuestos();
            }
        }
    }

    private void cambiarVista(String nombreFXML, ActionEvent evento) {
        try {
            URL recurso = App.class.getResource(Vistas + nombreFXML);
            if (recurso == null) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de navegación",
                        "No se encontró la vista: " + nombreFXML);
                return;
            }
            Parent raiz = FXMLLoader.load(recurso);
            Scene escena = ((Node) evento.getSource()).getScene();
            escena.setRoot(raiz);
        } catch (IOException | ClassCastException ex) {
            ex.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error de navegación",
                    "No se pudo abrir " + nombreFXML + ".\n" + ex.getMessage());
        }
    }
    @FXML
    private void agregarRepuesto() {
        TextField txtNombre = new TextField();
        TextField txtMarca = new TextField();
        TextField txtCodigo = new TextField();
        TextField txtStock = new TextField();
        TextField txtValor = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setPadding(new Insets(20));

        formulario.addRow(0, new Label("Nombre:"), txtNombre);
        formulario.addRow(1, new Label("Marca:"), txtMarca);
        formulario.addRow(2, new Label("Codigo:"), txtCodigo);
        formulario.addRow(3, new Label("Stock:"), txtStock);
        formulario.addRow(4, new Label("Valor:"), txtValor);

        Dialog<ButtonType> dialogo = new Dialog<>();
        dialogo.setTitle("Agregar repuesto");
        dialogo.getDialogPane().setContent(formulario);
        dialogo.getDialogPane().getButtonTypes().addAll(
                ButtonType.OK, ButtonType.CANCEL);

        Optional<ButtonType> respuesta = dialogo.showAndWait();

        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }

        try {
            int codigo = Integer.parseInt(txtCodigo.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            int valor = Integer.parseInt(txtValor.getText().trim());

            if (codigo <= 0 || stock < 0 || valor < 0) {
                throw new NumberFormatException();
            }

            Repuestos nuevo = new Repuestos(
                    txtNombre.getText().trim(),
                    txtMarca.getText().trim(),
                    codigo,
                    stock,
                    valor
            );

            Serv.agregarRepuesto(nuevo);

            if (tblRepuestos != null) {
                configurarTablaRepuestos();
            }

        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR,
                    "Dato invalido",
                    "Revisa el codigo, stock y valor.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private static GestionServicioTecnico crearServicioConDatosDeEjemplo() {
        GestionServicioTecnico servicio = new GestionServicioTecnico();
        servicio.agregarEquipos(new Equipos("Notebook", "Asus", "TUF Gaming F15", 201, 32,
                "SSD", 2000, "Intel Core i5", "GTX 1650", "No enciende", false));
        servicio.agregarEquipos(new Equipos("Notebook", "HP", "Pavilion 15", 202, 16,
                "SSD", 512, "Intel Core i7", "Intel Iris", "Pantalla dañada", false));
        servicio.agregarEquipos(new Equipos("PC", "Lenovo", "ThinkCentre M70", 203, 8,
                "HDD", 1000, "Intel Core i3", "Integrada", "Lentitud general", true));
        servicio.agregarRepuesto(new Repuestos("RAM", "Kingston", 101, 15, 25000));
        servicio.agregarRepuesto(new Repuestos("SSD 512GB", "Samsung", 102, 8, 45000));
        servicio.agregarRepuesto(new Repuestos("Pantalla 15.6\"", "LG", 103, 4, 60000));
        return servicio;
    }
}


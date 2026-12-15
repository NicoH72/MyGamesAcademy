package com.mygamesacademy.mygamesacademy.controller;

import com.mygamesacademy.mygamesacademy.model.Videojuego;
import com.mygamesacademy.mygamesacademy.repository.VideojuegoRepository;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.Modality;

public class PrincipalController {

    @FXML
    private TextField txtBuscar;

    @FXML
    private TableView<Videojuego> tablaVideojuegos;

    @FXML
    private TableColumn<Videojuego, String> colCodigo;

    @FXML
    private TableColumn<Videojuego, String> colTitulo;

    @FXML
    private TableColumn<Videojuego, String> colTipo;

    @FXML
    private TableColumn<Videojuego, String> colPlataforma;

    @FXML
    private TableColumn<Videojuego, String> colProveedor;

    @FXML
    private TableColumn<Videojuego, String> colStock;

    @FXML
    private TableColumn<Videojuego, String> colEstado;

    @FXML
    private TableColumn<Videojuego, String> colPrecio;

    private final VideojuegoRepository repository =
            new VideojuegoRepository();

    @FXML
    public void initialize() {

        colCodigo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getCodigo()));

        colTitulo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getTitulo()));

        colTipo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getTipo()));

        colPlataforma.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getPlataforma()));

        colProveedor.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getProveedor().getNombre()));

        colStock.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        String.valueOf(dato.getValue().getStock())));

        colEstado.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getEstado()));

        colPrecio.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        "$" + Math.round(
                                dato.getValue().calcularPrecioFinal())));

        txtBuscar.textProperty().addListener(
                (observable, anterior, nuevo) -> cargarTabla());

        cargarTabla();
    }

    private void cargarTabla() {

        try {

            tablaVideojuegos.setItems(
                    FXCollections.observableArrayList(
                            repository.buscar(txtBuscar.getText())
                    )
            );

        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void agregar() {
        abrirFormulario(null);
    }

    @FXML
    private void editar() {

        Videojuego seleccionado =
                tablaVideojuegos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Debe seleccionar un videojuego");
            return;
        }

        abrirFormulario(seleccionado);
    }

    @FXML
    private void eliminar() {

        Videojuego seleccionado =
                tablaVideojuegos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Debe seleccionar un videojuego");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Confirmar eliminacion");
        alerta.setHeaderText("Eliminar videojuego");
        alerta.setContentText(
                "Desea eliminar " + seleccionado.getTitulo() + "?");

        if (alerta.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {

                repository.eliminar(seleccionado.getCodigo());

                cargarTabla();

            } catch (Exception e) {
                mostrarAlerta(e.getMessage());
            }
        }
    }

    private void abrirFormulario(Videojuego videojuego) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/mygamesacademy/mygamesacademy/view/Formulario.fxml")
            );

            ScrollPane scroll = new ScrollPane(loader.load());
            scroll.setFitToWidth(true);
            scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

            Scene scene = new Scene(scroll, 620, 700);

            scene.getStylesheets().add(
                    getClass().getResource(
                            "/com/mygamesacademy/mygamesacademy/css/estilos.css"
                    ).toExternalForm()
            );

            FormularioController controller = loader.getController();

            if (videojuego != null) {
                controller.cargarVideojuego(videojuego);
            }

            Stage ventana = new Stage();

            ventana.setTitle("Formulario de videojuego");
            ventana.setScene(scene);
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.showAndWait();

            cargarTabla();

        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }
    }

    private void mostrarAlerta(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("MyGamesAcademy");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
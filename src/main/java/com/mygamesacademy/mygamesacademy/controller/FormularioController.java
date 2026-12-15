package com.mygamesacademy.mygamesacademy.controller;

import com.mygamesacademy.mygamesacademy.model.*;
import com.mygamesacademy.mygamesacademy.repository.*;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormularioController {

    @FXML
    private Label lblTitulo;

    @FXML
    private TextField txtCodigo, txtTitulo, txtPrecioBase,
            txtStock, txtTamanoGB, txtNombreProveedor,
            txtTelefonoProveedor, txtCorreoProveedor;

    @FXML
    private ComboBox<String> cmbTipo, cmbPlataforma,
            cmbGenero, cmbEstado, cmbFormato,
            cmbCondicion, cmbLicencia;

    @FXML
    private ComboBox<Proveedor> cmbProveedor;

    @FXML
    private CheckBox chkNuevoProveedor;

    private final VideojuegoRepository videojuegoRepository =
            new VideojuegoRepository();

    private final ProveedorRepository proveedorRepository =
            new ProveedorRepository();

    private boolean editando = false;

    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll("Fisico", "Digital");

        cmbPlataforma.getItems().addAll(
                "PC", "PlayStation", "Xbox", "Nintendo");

        cmbGenero.getItems().addAll(
                "Accion", "Aventura", "Deportes",
                "RPG", "Estrategia");

        cmbEstado.getItems().addAll(
                "Pendiente", "Disponible", "Retirado");

        cmbFormato.getItems().addAll(
                "DVD", "Cartucho", "Blu-ray");

        cmbCondicion.getItems().addAll(
                "Nuevo", "Usado");

        cmbLicencia.getItems().addAll(
                "Estandar", "Premium");

        cmbEstado.setValue("Pendiente");
        cmbEstado.setDisable(true);

        cmbTipo.setOnAction(evento -> habilitarCampos());

        chkNuevoProveedor.setOnAction(
                evento -> habilitarProveedor());

        cargarProveedores();
    }

    private void cargarProveedores() {

        try {

            cmbProveedor.getItems().setAll(
                    proveedorRepository.listar());

        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }
    }

    private void habilitarCampos() {

        boolean fisico = "Fisico".equals(cmbTipo.getValue());
        boolean digital = "Digital".equals(cmbTipo.getValue());

        cmbFormato.setDisable(!fisico);
        cmbCondicion.setDisable(!fisico);

        txtTamanoGB.setDisable(!digital);
        cmbLicencia.setDisable(!digital);
    }

    private void habilitarProveedor() {

        boolean nuevo = chkNuevoProveedor.isSelected();

        cmbProveedor.setDisable(nuevo);

        txtNombreProveedor.setDisable(!nuevo);
        txtTelefonoProveedor.setDisable(!nuevo);
        txtCorreoProveedor.setDisable(!nuevo);
    }

    public void cargarVideojuego(Videojuego videojuego) {

        editando = true;

        lblTitulo.setText("Editar videojuego");

        txtCodigo.setText(videojuego.getCodigo());
        txtCodigo.setDisable(true);

        txtTitulo.setText(videojuego.getTitulo());

        cmbTipo.setValue(videojuego.getTipo());

        cmbPlataforma.setValue(videojuego.getPlataforma());

        cmbGenero.setValue(videojuego.getGenero());

        txtPrecioBase.setText(
                String.valueOf(videojuego.getPrecioBase()));

        txtStock.setText(
                String.valueOf(videojuego.getStock()));

        cmbEstado.setValue(videojuego.getEstado());
        cmbEstado.setDisable(false);

        for (Proveedor proveedor : cmbProveedor.getItems()) {

            if (proveedor.getId() ==
                    videojuego.getProveedor().getId()) {

                cmbProveedor.setValue(proveedor);
                break;
            }
        }

        if (videojuego instanceof VideojuegoFisico fisico) {

            cmbFormato.setValue(fisico.getFormato());
            cmbCondicion.setValue(fisico.getCondicion());

        } else if (videojuego instanceof VideojuegoDigital digital) {

            txtTamanoGB.setText(
                    String.valueOf(digital.getTamanoGB()));

            cmbLicencia.setValue(digital.getTipoLicencia());
        }

        habilitarCampos();
    }

    @FXML
    private void guardar() {

        try {

            String codigo = txtCodigo.getText().trim();
            String titulo = txtTitulo.getText().trim();
            String tipo = cmbTipo.getValue();
            String plataforma = cmbPlataforma.getValue();
            String genero = cmbGenero.getValue();

            int precioBase = Integer.parseInt(
                    txtPrecioBase.getText().trim());

            int stock = Integer.parseInt(
                    txtStock.getText().trim());

            Proveedor proveedor;

            boolean nuevoProveedor =
                    chkNuevoProveedor.isSelected();

            if (nuevoProveedor) {

                proveedor = new Proveedor(
                        0,
                        txtNombreProveedor.getText().trim(),
                        txtTelefonoProveedor.getText().trim(),
                        txtCorreoProveedor.getText().trim()
                );

            } else {

                proveedor = cmbProveedor.getValue();

                if (proveedor == null) {

                    throw new IllegalArgumentException(
                            "Debe seleccionar un proveedor");
                }
            }

            Videojuego videojuego;

            if ("Fisico".equals(tipo)) {

                videojuego = new VideojuegoFisico(
                        codigo,
                        titulo,
                        plataforma,
                        genero,
                        precioBase,
                        stock,
                        proveedor,
                        cmbFormato.getValue(),
                        cmbCondicion.getValue()
                );

            } else if ("Digital".equals(tipo)) {

                double tamanoGB = Double.parseDouble(
                        txtTamanoGB.getText().trim());

                videojuego = new VideojuegoDigital(
                        codigo,
                        titulo,
                        plataforma,
                        genero,
                        precioBase,
                        stock,
                        proveedor,
                        tamanoGB,
                        cmbLicencia.getValue()
                );

            } else {

                throw new IllegalArgumentException(
                        "Debe seleccionar un tipo de videojuego");
            }

            videojuego.setEstado(cmbEstado.getValue());

            if (!editando &&
                    videojuegoRepository.buscarPorCodigo(codigo) != null) {

                throw new IllegalArgumentException(
                        "Ya existe un videojuego con ese codigo");
            }

            if (nuevoProveedor) {
                proveedorRepository.agregar(proveedor);
            }

            if (editando) {

                videojuegoRepository.actualizar(videojuego);

            } else {

                videojuegoRepository.agregar(videojuego);
            }

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);

            alerta.setTitle("MyGamesAcademy");
            alerta.setHeaderText(null);
            alerta.setContentText("Videojuego guardado correctamente");
            alerta.showAndWait();

            cerrarVentana();

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    "Debe ingresar valores numericos validos");

        } catch (Exception e) {

            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {

        Stage ventana = (Stage) txtCodigo.getScene().getWindow();

        ventana.close();
    }

    private void mostrarAlerta(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("MyGamesAcademy");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
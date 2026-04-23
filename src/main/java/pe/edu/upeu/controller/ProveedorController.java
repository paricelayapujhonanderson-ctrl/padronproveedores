package pe.edu.upeu.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import pe.edu.upeu.enums.EstatusProveedor;
import pe.edu.upeu.model.Proveedor;
import pe.edu.upeu.service.ProveedorService;
import pe.edu.upeu.service.ProveedorServiceImp;

/**
 * Controlador de la vista. Se encarga de construir la interfaz (View) 
 * y manejar los eventos conectando con el Servicio (Service).
 */
public class ProveedorController extends BorderPane {

    // Aplicación del concepto de Polimorfismo y Abstracción.
    // Usamos la Interfaz como tipo, pero instanciamos la implementación.
    private ProveedorService service;
    
    // Controles de Formulario
    private TextField txtNombre;
    private TextField txtRfc;
    private TextField txtGiro;
    private TextField txtTelefono;
    private TextField txtCorreo;
    
    // ComboBox para el Enum EstatusProveedor
    private ComboBox<EstatusProveedor> cbEstatus;
    
    // Botones de acción
    private Button btnGuardar;
    private Button btnActualizar;
    private Button btnEliminar;
    private Button btnActivarDesactivar;
    private Button btnLimpiar;

    // Componentes de Tabla
    private TableView<Proveedor> tablaProveedores;
    private ObservableList<Proveedor> observableProveedores;

    // Estado para saber qué proveedor estamos editando
    private Proveedor proveedorSeleccionado = null;

    /**
     * Constructor del Controlador/Vista.
     */
    public ProveedorController() {
        // Instanciamos el servicio (Polimorfismo)
        service = new ProveedorServiceImp();
        
        // Llamado para construir la GUI
        inicializarComponentes();
    }

    /**
     * Construye y organiza todos los nodos de JavaFX.
     */
    private void inicializarComponentes() {
        setPadding(new Insets(20));
        setStyle("-fx-background-color: #f4f6f9;"); // Color de fondo global
        
        // --- 1. TÍTULO SUPERIOR ---
        Label lblTitulo = new Label("Padrón de Proveedores Gubernamentales");
        lblTitulo.setFont(Font.font("System", FontWeight.BOLD, 22));
        lblTitulo.setTextFill(javafx.scene.paint.Color.web("#2c3e50"));
        lblTitulo.setPadding(new Insets(0, 0, 20, 0));
        setTop(lblTitulo);
        BorderPane.setAlignment(lblTitulo, Pos.CENTER);

        // --- 2. PANEL IZQUIERDO (FORMULARIO) ---
        GridPane gridForm = new GridPane();
        gridForm.setVgap(15);
        gridForm.setHgap(10);
        gridForm.setPadding(new Insets(15, 20, 15, 15));
        gridForm.setStyle("-fx-background-color: white; -fx-background-radius: 8px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");

        txtNombre = new TextField();
        txtNombre.setPromptText("Razón Social");
        txtRfc = new TextField();
        txtRfc.setPromptText("Ej. ABC123456T9");
        txtGiro = new TextField();
        txtGiro.setPromptText("Sector tecnológico, salud, etc.");
        txtTelefono = new TextField();
        txtTelefono.setPromptText("Ej. 555-1234");
        txtCorreo = new TextField();
        txtCorreo.setPromptText("contacto@empresa.com");
        
        // ComboBox con los valores del Enum
        cbEstatus = new ComboBox<>();
        cbEstatus.getItems().addAll(EstatusProveedor.values()); // Poblamos con (ACTIVO, INACTIVO)
        cbEstatus.setValue(EstatusProveedor.ACTIVO); // Por defecto activo

        // Agregando elementos al layout
        gridForm.add(new Label("Razón Social:"), 0, 0);
        gridForm.add(txtNombre, 1, 0);
        
        gridForm.add(new Label("RFC (Único):"), 0, 1);
        gridForm.add(txtRfc, 1, 1);
        
        gridForm.add(new Label("Giro (Sector):"), 0, 2);
        gridForm.add(txtGiro, 1, 2);
        
        gridForm.add(new Label("Teléfono:"), 0, 3);
        gridForm.add(txtTelefono, 1, 3);
        
        gridForm.add(new Label("Correo electrónico:"), 0, 4);
        gridForm.add(txtCorreo, 1, 4);
        
        gridForm.add(new Label("Estatus:"), 0, 5);
        gridForm.add(cbEstatus, 1, 5);

        // Botones (Operaciones CRUD)
        HBox boxBotonesArriba = new HBox(10);
        HBox boxBotonesAbajo = new HBox(10);
        boxBotonesArriba.setPadding(new Insets(10, 0, 0, 0));
        
        btnGuardar = new Button("Guardar");
        btnActualizar = new Button("Actualizar");
        btnEliminar = new Button("Eliminar");
        btnActivarDesactivar = new Button("Activar/Desact.");
        btnLimpiar = new Button("Limpiar");

        // Estilización de botones
        btnGuardar.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnActualizar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnEliminar.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnActivarDesactivar.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        btnLimpiar.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
        
        // Botones deshabilitados hasta que se seleccione algo en la tabla
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
        btnActivarDesactivar.setDisable(true);

        boxBotonesArriba.getChildren().addAll(btnGuardar, btnLimpiar);
        boxBotonesAbajo.getChildren().addAll(btnActualizar, btnEliminar, btnActivarDesactivar);
        
        VBox contBotones = new VBox(10);
        contBotones.getChildren().addAll(boxBotonesArriba, boxBotonesAbajo);
        
        gridForm.add(contBotones, 0, 6, 2, 1);
        
        VBox panelIzquierdo = new VBox(20);
        panelIzquierdo.setPadding(new Insets(0, 20, 0, 0));
        panelIzquierdo.getChildren().addAll(gridForm);
        setLeft(panelIzquierdo);

        // --- 3. PANEL CENTRAL (TABLA) ---
        tablaProveedores = new TableView<>();
        observableProveedores = FXCollections.observableArrayList();
        tablaProveedores.setItems(observableProveedores);
        tablaProveedores.setStyle("-fx-background-color: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        
        TableColumn<Proveedor, String> colNombre = new TableColumn<>("Razón Social");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNombre.setPrefWidth(160);
        
        TableColumn<Proveedor, String> colRfc = new TableColumn<>("RFC");
        colRfc.setCellValueFactory(new PropertyValueFactory<>("rfc"));
        colRfc.setPrefWidth(120);
        
        TableColumn<Proveedor, String> colGiro = new TableColumn<>("Giro");
        colGiro.setCellValueFactory(new PropertyValueFactory<>("giro"));
        colGiro.setPrefWidth(120);
        
        TableColumn<Proveedor, String> colTel = new TableColumn<>("Teléfono");
        colTel.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colTel.setPrefWidth(100);
        
        TableColumn<Proveedor, String> colEstado = new TableColumn<>("Estado");
        // Enlaza con el método getEstatus() o getEstadoNombre() de la clase Proveedor
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoNombre"));
        colEstado.setPrefWidth(80);

        tablaProveedores.getColumns().addAll(colNombre, colRfc, colGiro, colTel, colEstado);
        
        setCenter(tablaProveedores);

        // --- 4. MANEJO DE EVENTOS ---
        
        // Eventos On-Click de los botones
        btnGuardar.setOnAction(e -> handleGuardar());
        btnActualizar.setOnAction(e -> handleActualizar());
        btnEliminar.setOnAction(e -> handleEliminar());
        btnActivarDesactivar.setOnAction(e -> handleCambiarEstatus());
        btnLimpiar.setOnAction(e -> limpiarFormulario());

        // Evento que se dispara al hacer clic en una fila de la tabla (Selección)
        tablaProveedores.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                proveedorSeleccionado = newSel;
                llenarFormulario(newSel);
                // Bloquea guardar para prevenir duplicidad accidental y habilita modificación
                btnGuardar.setDisable(true);
                btnActualizar.setDisable(false);
                btnEliminar.setDisable(false);
                btnActivarDesactivar.setDisable(false);
            }
        });

        // Cargamos los datos iniciales (vacío inicialmente)
        actualizarTabla();
    }

    /**
     * Lógica para el botón Guardar.
     */
    private void handleGuardar() {
        try {
            // Creamos un nuevo objeto usando el constructor de la clase Proveedor
            Proveedor p = new Proveedor(
                txtNombre.getText().trim(),
                txtRfc.getText().trim(),
                txtGiro.getText().trim(),
                txtTelefono.getText().trim(),
                txtCorreo.getText().trim(),
                cbEstatus.getValue()
            );

            // Llamamos a la lógica de negocio (Servicio)
            service.crearProveedor(p);
            
            mostrarAlerta("Éxito", "Proveedor registrado correctamente.", Alert.AlertType.INFORMATION);
            limpiarFormulario();
            actualizarTabla();
        } catch (Exception ex) {
            // Si la validación falla (ej. correo sin @, RFC duplicado), mostramos el error
            mostrarAlerta("Error de Registro", ex.getMessage(), Alert.AlertType.ERROR);
        }
    }

    /**
     * Lógica para el botón Actualizar.
     */
    private void handleActualizar() {
        if (proveedorSeleccionado == null) return;
        
        try {
            // Modificamos el objeto con los datos del form (Encapsulamiento a través de Setters)
            proveedorSeleccionado.setNombre(txtNombre.getText().trim());
            proveedorSeleccionado.setRfc(txtRfc.getText().trim());
            proveedorSeleccionado.setGiro(txtGiro.getText().trim());
            proveedorSeleccionado.setTelefono(txtTelefono.getText().trim());
            proveedorSeleccionado.setCorreo(txtCorreo.getText().trim());
            proveedorSeleccionado.setEstatus(cbEstatus.getValue());

            // Ordenamos al Service que consolide los cambios
            service.actualizarProveedor(proveedorSeleccionado);
            
            mostrarAlerta("Éxito", "Proveedor actualizado con éxito.", Alert.AlertType.INFORMATION);
            limpiarFormulario();
            actualizarTabla();
        } catch (Exception ex) {
            mostrarAlerta("Error de Actualización", ex.getMessage(), Alert.AlertType.ERROR);
        }
    }

    /**
     * Lógica para el botón Eliminar.
     */
    private void handleEliminar() {
        if (proveedorSeleccionado != null) {
            // Cuadro de confirmación antes de borrar
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirmar Eliminación");
            confirm.setHeaderText("Borrar a: " + proveedorSeleccionado.getNombre());
            confirm.setContentText("Esta acción no es reversible. ¿Continuar?");
            
            confirm.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) {
                    try {
                        service.eliminarProveedor(proveedorSeleccionado.getId());
                        limpiarFormulario();
                        actualizarTabla();
                    } catch (Exception ex) {
                        mostrarAlerta("No se pudo eliminar", ex.getMessage(), Alert.AlertType.ERROR);
                    }
                }
            });
        }
    }

    /**
     * Lógica para Alternar Estatus (Activar/Desactivar).
     */
    private void handleCambiarEstatus() {
        if (proveedorSeleccionado != null) {
            try {
                // Modifica el estado utilizando el identificador
                service.cambiarEstatusProveedor(proveedorSeleccionado.getId());
                limpiarFormulario();
                actualizarTabla();
            } catch (Exception ex) {
                mostrarAlerta("Error de Estatus", ex.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    // --- FUNCIONES AUXILIARES ---

    /**
     * Toma los datos de un objeto y los carga en el Formulario.
     */
    private void llenarFormulario(Proveedor p) {
        txtNombre.setText(p.getNombre());
        txtRfc.setText(p.getRfc());
        txtGiro.setText(p.getGiro());
        txtTelefono.setText(p.getTelefono());
        txtCorreo.setText(p.getCorreo());
        cbEstatus.setValue(p.getEstatus());
    }

    /**
     * Reinicia el Formulario a su estado en blanco.
     */
    private void limpiarFormulario() {
        proveedorSeleccionado = null;
        txtNombre.clear();
        txtRfc.clear();
        txtGiro.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        cbEstatus.setValue(EstatusProveedor.ACTIVO); // Resetea el estatus a su constante base

        tablaProveedores.getSelectionModel().clearSelection();
        btnGuardar.setDisable(false);
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
        btnActivarDesactivar.setDisable(true);
    }

    /**
     * Sincroniza la tabla con los datos del Repositorio.
     */
    private void actualizarTabla() {
        observableProveedores.setAll(service.listarProveedores());
        tablaProveedores.refresh();
    }

    /**
     * Método centralizado para mostrar mensajes informativos o de error.
     */
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

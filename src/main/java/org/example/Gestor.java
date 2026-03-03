package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.awt.*;

import static javafx.application.Application.launch;

public class Gestor extends Application {

    private Stage ventanaComponentes;
    private BorderPane contenedorPrincipal;
    private ComboBox<String> selectorLayout;

    // Componentes de la ventana secundaria
    private Label etiqueta1, etiqueta2;
    private Button boton1, boton2;
    private TextField campoTexto;
    private CheckBox casilla;
    private ChoiceBox<String> selector;

    public void start(Stage ventanaPrincipal) {

        ventanaPrincipal.setTitle("Gestor de Layouts");
        VBox vboxPrincipal = new VBox(10);
        vboxPrincipal.setPadding(new Insets(15));
        vboxPrincipal.setStyle("-fx-font-size: 12px;-fx-background-color:#FF8A8A");

        Label instruccion1 = new Label("Selecciona un gestor de disposicion:");
        instruccion1.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        selectorLayout = new ComboBox<>();
        selectorLayout.getItems().addAll(
                "VBox (Vertical)",
                "HBox (Horizontal)",
                "BorderPane",
                "GridPane",
                "FlowPane",
                "StackPane",
                "TilePane"
        );
        selectorLayout.setValue("VBox (Vertical)");
        selectorLayout.setPrefWidth(250);


        selectorLayout.setOnAction(e -> actualizarLayout(selectorLayout.getValue()));

        // Botón para abrir la ventana de componentes
        Button botonAbrirVentana = new Button("Ver la ventana de componentes");
        botonAbrirVentana.setPrefWidth(250);
        botonAbrirVentana.setStyle("-fx-font-size: 12px; -fx-padding: 10px;");
        botonAbrirVentana.setOnAction(e -> abrirVentanaComponentes());

        Label instruccion2 = new Label(
                "No cierres la ventana de componentes solo cambialos \n" +
                "en el selector :)\n"+
                "Elaborado por: Emily Benites Coyoc  ");
        instruccion1.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

        vboxPrincipal.getChildren().addAll(
                instruccion1,
                selectorLayout,
                botonAbrirVentana,
                instruccion2
        );

        Scene escenaPrincipal = new Scene(vboxPrincipal, 350, 200);
        ventanaPrincipal.setScene(escenaPrincipal);
        ventanaPrincipal.show();
    }

    private void abrirVentanaComponentes() {
        if (ventanaComponentes == null) {
            ventanaComponentes = new Stage();
            ventanaComponentes.setTitle("Componentes - " + selectorLayout.getValue());
            ventanaComponentes.setWidth(600);
            ventanaComponentes.setHeight(400);

            contenedorPrincipal = new BorderPane();
           Componentes();
            actualizarLayout(selectorLayout.getValue());

            Scene escenaComponentes = new Scene(contenedorPrincipal);
            ventanaComponentes.setScene(escenaComponentes);
            ventanaComponentes.show();
        }
    }

    private void Componentes() {
        etiqueta1 = new Label("Holaa");
        etiqueta1.setStyle("-fx-font-size: 14px; -fx-padding: 10px;");

        etiqueta2 = new Label("De Emily");
        etiqueta2.setStyle("-fx-font-size: 14px; -fx-padding: 10px;");


        boton1 = new Button("Click?");
        boton1.setPrefSize(100, 40);
        boton1.setStyle("-fx-font-size: 12px;");

        boton2 = new Button("Click 2?");
        boton2.setPrefSize(100, 40);
        boton2.setStyle("-fx-font-size: 12px;");


        campoTexto = new TextField();
        campoTexto.setPromptText("Ingresa tu nombre :)");
        campoTexto.setPrefWidth(150);


        casilla = new CheckBox("TACOS");
        casilla.setStyle("-fx-font-size: 12px;");


        selector = new ChoiceBox<>();
        selector.getItems().addAll("Res", "Pastor", "Chuleta");
        selector.setValue("Res");
    }

    private void actualizarLayout(String layoutSeleccionado) {
        if (ventanaComponentes == null) return;

        ventanaComponentes.setTitle("Componentes - " + layoutSeleccionado);

        contenedorPrincipal.setCenter(null);
        contenedorPrincipal.setTop(null);
        contenedorPrincipal.setBottom(null);
        contenedorPrincipal.setLeft(null);
        contenedorPrincipal.setRight(null);

        Pane nuevoLayout = switch (layoutSeleccionado) {
            case "VBox (Vertical)" -> crearVBox();
            case "HBox (Horizontal)" -> crearHBox();
            case "BorderPane" -> crearBorderPane();
            case "GridPane" -> crearGridPane();
            case "FlowPane" -> crearFlowPane();
            case "StackPane" -> crearStackPane();
            case "TilePane" -> crearTilePane();
            default -> null;
        };

        if (nuevoLayout != null) {
            contenedorPrincipal.setCenter(nuevoLayout);
        }
    }


    private Pane crearVBox() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(15));
        vbox.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#CBF3BB");
        vbox.getChildren().addAll(
                etiqueta1,
                boton1,
                campoTexto,
                casilla,
                boton2,
                etiqueta2,
                selector
        );
        return vbox;
    }

    /**
     * Crea un layout HBox
     */
    private Pane crearHBox() {
        HBox hbox = new HBox(15);
        hbox.setPadding(new Insets(15));
        hbox.setAlignment(Pos.CENTER_LEFT);
        hbox.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#B7A3E3");
        hbox.getChildren().addAll(
                etiqueta1,
                boton1,
                campoTexto,
                casilla,
                boton2
        );
        return hbox;
    }

    private Pane crearBorderPane() {
        BorderPane bp = new BorderPane();
        bp.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#C4E1F6");

        HBox top = new HBox(10);
        top.setPadding(new Insets(10));
        top.setStyle("-fx-background-color: #7AB2D3;");
        top.getChildren().addAll(etiqueta1, boton1);
        bp.setTop(top);

        VBox center = new VBox(10);
        center.setPadding(new Insets(10));
        center.setAlignment(Pos.CENTER);
        center.getChildren().addAll(campoTexto, casilla, selector);
        bp.setCenter(center);


        HBox bottom = new HBox(10);
        bottom.setPadding(new Insets(10));
        bottom.setStyle("-fx-background-color: #7AB2D3;");
        bottom.getChildren().addAll(boton2, etiqueta2);
        bp.setBottom(bottom);

        return bp;
    }

    private Pane crearGridPane() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#F9DFDF");

        grid.add(etiqueta1, 0, 0);
        grid.add(boton1, 1, 0);
        grid.add(campoTexto, 0, 1);
        grid.add(casilla, 1, 1);
        grid.add(boton2, 0, 2);
        grid.add(etiqueta2, 1, 2);
        grid.add(selector, 0, 3, 2, 1);

        return grid;
    }

    private Pane crearFlowPane() {
        FlowPane flow = new FlowPane(10, 10);
        flow.setPadding(new Insets(15));
        flow.setAlignment(Pos.CENTER);
        flow.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#FFD6BA");
        flow.getChildren().addAll(
                etiqueta1,
                boton1,
                campoTexto,
                casilla,
                boton2,
                etiqueta2,
                selector
        );
        return flow;
    }

    private Pane crearStackPane() {
        StackPane stack = new StackPane();
        stack.setPadding(new Insets(15));
        stack.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#F8F7BA");

        VBox contenido = new VBox(10);
        contenido.setPadding(new Insets(15));
        contenido.setAlignment(Pos.TOP_CENTER);
        contenido.setStyle("-fx-background-color: rgba(255,255,255,0.9);");
        contenido.getChildren().addAll(
                etiqueta1,
                boton1,
                campoTexto,
                casilla,
                boton2,
                etiqueta2,
                selector
        );

        stack.getChildren().add(contenido);
        return stack;
    }

    /**
     * Crea un layout TilePane
     */
    private Pane crearTilePane() {
        TilePane tile = new TilePane();
        tile.setPadding(new Insets(15));
        tile.setHgap(10);
        tile.setVgap(10);
        tile.setPrefColumns(3);
        tile.setStyle("-fx-border-color: #F5F5F7; -fx-border-width: 2;-fx-background-color:#D9C4B0");
        tile.getChildren().addAll(
                etiqueta1,
                boton1,
                campoTexto,
                casilla,
                boton2,
                etiqueta2,
                selector
        );
        return tile;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

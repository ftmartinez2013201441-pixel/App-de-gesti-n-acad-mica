/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafx;

import conexion.Conexion;
import java.awt.Desktop;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TareasRecibidas {

    private static ObservableList<String> datos = FXCollections.observableArrayList();
    private static ObservableList<Integer> ids = FXCollections.observableArrayList();

    public static void mostrar() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#eef5ff;");

        // ENCABEZADO
        Label titulo = new Label("📥 TAREAS RECIBIDAS");
        titulo.setStyle("-fx-font-size:22px;-fx-font-weight:bold;-fx-text-fill:white;");

        Button volver = new Button("⬅ Volver");
        volver.setOnAction(e -> ((Stage) volver.getScene().getWindow()).close());

        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);

        HBox header = new HBox(20, titulo, espacio, volver);
        header.setPadding(new Insets(15));
        header.setStyle("-fx-background-color:#42a5f5;");
        root.setTop(header);

        // LISTA 
        ListView<String> lista = new ListView<>();
        lista.setItems(datos);

        cargarDatos();

        root.setCenter(lista);

        // PANEL DERECHO 
        VBox panel = new VBox(12);
        panel.setPadding(new Insets(15));
        panel.setAlignment(Pos.CENTER);
        panel.setPrefWidth(220);
        panel.setStyle("-fx-background-color:white;");

        Label acciones = new Label("⚙ Acciones");
        acciones.setStyle("-fx-font-weight:bold;-fx-text-fill:#2196F3;");

        TextField nota = new TextField();
        nota.setPromptText("Nota (0-10)");

        Button calificar = new Button("⭐ Calificar");
        Button abrir = new Button("📂 Abrir PDF");
        Button eliminar = new Button("🗑 Eliminar");

        calificar.setStyle("-fx-background-color:#42a5f5;-fx-text-fill:white;");
        abrir.setStyle("-fx-background-color:#26c6da;-fx-text-fill:white;");
        eliminar.setStyle("-fx-background-color:#ef5350;-fx-text-fill:white;");

        // CALIFICAR
        calificar.setOnAction(e -> {

            int index = lista.getSelectionModel().getSelectedIndex();
            if (index < 0) return;

            try {

                int id = ids.get(index);

                double notaVal = Double.parseDouble(nota.getText());

                Connection con = Conexion.conectar();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE SYSTEM.ENTREGAS SET NOTA=?, ESTADO='CORREGIDO' WHERE ID=?"
                );

                ps.setDouble(1, notaVal);
                ps.setInt(2, id);

                ps.executeUpdate();

                cargarDatos();

                lista.setItems(datos);
                lista.refresh();

                lista.getSelectionModel().clearSelection();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ABRIR PDF
        abrir.setOnAction(e -> {

            int index = lista.getSelectionModel().getSelectedIndex();
            if (index < 0) return;

            try {

                int id = ids.get(index);

                Connection con = Conexion.conectar();

                PreparedStatement ps = con.prepareStatement(
                    "SELECT ARCHIVO FROM SYSTEM.ENTREGAS WHERE ID=?"
                );

                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    String ruta = rs.getString("ARCHIVO");

                    if (ruta != null && !ruta.isEmpty()) {
                        Desktop.getDesktop().open(new File(ruta));
                    }
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ELIMINAR
        eliminar.setOnAction(e -> {

            int index = lista.getSelectionModel().getSelectedIndex();
            if (index < 0) return;

            try {

                int id = ids.get(index);

                Connection con = Conexion.conectar();

                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM SYSTEM.ENTREGAS WHERE ID=?"
                );

                ps.setInt(1, id);
                ps.executeUpdate();
                cargarDatos();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        panel.getChildren().addAll(acciones, nota, calificar, abrir, eliminar);
        root.setRight(panel);

        Stage stage = new Stage();
        stage.setScene(new Scene(root, 900, 600));
        stage.setTitle("Tareas Recibidas");
        stage.show();
    }

    // CARGAR DATOS
    private static void cargarDatos() {

        datos.clear();
        ids.clear();

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(
                "SELECT ID, ALUMNO, TAREA, NOTA FROM SYSTEM.ENTREGAS"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ids.add(rs.getInt("ID"));

                datos.add(
                    "👨‍🎓 " + rs.getString("ALUMNO")
                    + " | 📝 " + rs.getString("TAREA")
                    + " | ⭐ " + rs.getString("NOTA")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
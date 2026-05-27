/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafx;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MisCalificaciones {

    public static void mostrar(String usuario) {

        // USUSARIO PRINCIPAL

        BorderPane root =
            new BorderPane();

        root.setStyle(
            "-fx-background-color:#eef5ff;"
        );

        // ENCABEZADO

        Label titulo =
            new Label(
                "⭐ MIS CALIFICACIONES"
            );

        titulo.setStyle(

            "-fx-font-size:28px;" +

            "-fx-font-weight:bold;" +

            "-fx-text-fill:white;"
        );

        Label subtitulo =
            new Label(
                "Consulta tus notas y entregas"
            );

        subtitulo.setStyle(

            "-fx-font-size:14px;" +

            "-fx-text-fill:white;"
        );

        VBox textos =
            new VBox(
                5,
                titulo,
                subtitulo
            );

        Button volver =
            new Button(
                "⬅ Volver"
            );

        volver.setStyle(

            "-fx-background-color:white;" +

            "-fx-text-fill:#2196F3;" +

            "-fx-font-size:14px;" +

            "-fx-font-weight:bold;" +

            "-fx-background-radius:12;" +

            "-fx-padding:10 20;"
        );

        volver.setOnAction(e -> {

            ((Stage)
                volver.getScene()
                       .getWindow())
                       .close();
        });

        Region espacio =
            new Region();

        HBox.setHgrow(
            espacio,
            Priority.ALWAYS
        );

        HBox header =
            new HBox(
                20,
                textos,
                espacio,
                volver
            );

        header.setAlignment(
            Pos.CENTER_LEFT
        );

        header.setPadding(
            new Insets(20)
        );

        header.setStyle(
            "-fx-background-color:#42a5f5;"
        );

        root.setTop(header);

        // LISTA

        ListView<String> lista =
            new ListView<>();

        lista.setFixedCellSize(160);

        lista.setStyle(

            "-fx-background-radius:18;" +

            "-fx-border-radius:18;" +

            "-fx-control-inner-background:white;" +

            "-fx-font-size:14px;"
        );

        ObservableList<String> datos =
            FXCollections.observableArrayList();

        try {

            Connection con =
                Conexion.conectar();

            String sql =

                "SELECT ASIGNATURA, " +

                "TAREA, " +

                "ESTADO, " +

                "NOTA " +

                "FROM SYSTEM.ENTREGAS " +

                "WHERE ALUMNO=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, usuario);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                String nota =
                    rs.getString("NOTA");

                if (nota == null) {

                    nota = "Sin corregir";
                }

                datos.add(

                    "📘 Módulo: "
                    + rs.getString("ASIGNATURA")

                    + "\n📝 Tarea: "
                    + rs.getString("TAREA")

                    + "\n📌 Estado: "
                    + rs.getString("ESTADO")

                    + "\n⭐ Nota: "
                    + nota
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        lista.setItems(datos);

        VBox center =
            new VBox(20);

        center.setPadding(
            new Insets(25)
        );

        center.getChildren().add(
            lista
        );

        root.setCenter(center);

        // PANEL DERECHO

        VBox panel =
            new VBox(20);

        panel.setAlignment(
            Pos.CENTER
        );

        panel.setPadding(
            new Insets(25)
        );

        panel.setPrefWidth(260);

        panel.setStyle(
            "-fx-background-color:white;"
        );

        panel.setEffect(

            new DropShadow(
                15,
                Color.rgb(0,0,0,0.10)
            )
        );

        Label info =
            new Label(
                "📊 INFORMACIÓN"
            );

        info.setStyle(

            "-fx-font-size:20px;" +

            "-fx-font-weight:bold;" +

            "-fx-text-fill:#2196F3;"
        );

        Label texto =
            new Label(

                "Aquí puedes ver:\n\n"

                + "✔ Tus tareas entregadas\n\n"

                + "✔ Estado de corrección\n\n"

                + "✔ Notas asignadas\n\n"

                + "✔ Módulos enviados"
            );

        texto.setStyle(
            "-fx-font-size:14px;"
        );

        panel.getChildren().addAll(
            info,
            texto
        );

        root.setRight(panel);

        // VISTA

        Scene scene =
            new Scene(
                root,
                1400,
                850
            );

        Stage stage =
            new Stage();

        stage.setTitle(
            "Mis Calificaciones"
        );

        stage.setScene(scene);

        stage.show();
    }
}
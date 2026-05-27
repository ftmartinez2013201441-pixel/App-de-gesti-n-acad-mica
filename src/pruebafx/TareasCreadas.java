/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package pruebafx;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.format.DateTimeFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TareasCreadas {

    public static void mostrar(String usuario) {

        // ZONA INFERIOR

        BorderPane root = new BorderPane();

        root.setStyle(
            "-fx-background-color:#eef4ff;"
        );

        // ENCABEZADO

        Label titulo = new Label(
            "📝 TAREAS CREADAS"
        );

        titulo.setStyle(
            "-fx-font-size:24px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:white;"
        );

        Label subtitulo = new Label(
            "Administrador: " + usuario
        );

        subtitulo.setStyle(
            "-fx-font-size:14px;" +
            "-fx-text-fill:white;"
        );

        VBox headerText =
            new VBox(5,
                titulo,
                subtitulo
            );

        Button volver =
            new Button("⬅ Volver");

        volver.setStyle(
            "-fx-background-color:white;" +
            "-fx-text-fill:#2196F3;" +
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
                headerText,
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

        lista.setPrefHeight(500);

        lista.setStyle(
            "-fx-background-radius:15;" +
            "-fx-border-radius:15;" +
            "-fx-font-size:15px;" +
            "-fx-control-inner-background:white;"
        );

        ObservableList<String> datos =
            FXCollections.observableArrayList();

        try {

            Connection con =
                Conexion.conectar();

            String sql =
                "SELECT ASIGNATURA, TAREA, FECHA_ENTREGA " +
                "FROM SYSTEM.TAREAS " +
                "WHERE CREADA_POR=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, usuario);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                String asignatura =
                    rs.getString("ASIGNATURA");

                String tarea =
                    rs.getString("TAREA");

                java.sql.Date fechaSQL =
                    rs.getDate("FECHA_ENTREGA");

                String fecha =
                    fechaSQL.toLocalDate()
                            .format(
                                DateTimeFormatter.ofPattern(
                                    "dd/MM/yyyy"
                                )
                            );

                datos.add(

                    "📘 "
                    + asignatura

                    + "\n📝 "
                    + tarea

                    + "\n📅 Entrega: "
                    + fecha
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        lista.setItems(datos);

        VBox center =
            new VBox(lista);

        center.setPadding(
            new Insets(25)
        );

        root.setCenter(center);

        // BOTONES

        Button editar =
            new Button("✏ Editar tarea");

        Button eliminar =
            new Button("🗑 Eliminar tarea");

        editar.setPrefWidth(220);
        eliminar.setPrefWidth(220);

        editar.setStyle(
            "-fx-background-color:#42a5f5;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:12;" +
            "-fx-padding:12;"
        );

        eliminar.setStyle(
            "-fx-background-color:#ef5350;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:12;" +
            "-fx-padding:12;"
        );

        // ELIMINAR

        eliminar.setOnAction(e -> {

            String seleccion =
                lista.getSelectionModel()
                     .getSelectedItem();

            if (seleccion == null) {

                Alert a = new Alert(
                Alert.AlertType.WARNING);

                a.setHeaderText(null);
                a.setContentText(
                    "Selecciona una tarea"
                );

                a.show();

                return;
            }

            try {

                String tareaReal = seleccion.split("\n")[1].replace("📝 ", "");

                Connection con = Conexion.conectar();

                // BORRAR TAREA
                String sql =
                    "DELETE FROM SYSTEM.TAREAS " +
                    "WHERE TAREA=? " +
                    "AND CREADA_POR=?";

                PreparedStatement ps =
                    con.prepareStatement(sql);

                ps.setString(1, tareaReal);
                ps.setString(2, usuario);
                ps.executeUpdate();

                // BORRAR ENTREGAS RELACIONADAS
                String sql2 =
                    "DELETE FROM ENTREGAS " +
                    "WHERE TAREA=?";

                PreparedStatement ps2 =
                    con.prepareStatement(sql2);

                ps2.setString(1, tareaReal);
                ps2.executeUpdate();
                
                datos.remove(seleccion);

                Alert ok = new Alert(
                Alert.AlertType.INFORMATION);

                ok.setHeaderText(null);
                ok.setContentText(
                    "Tarea eliminada correctamente"
                );

                ok.show();

            } catch (Exception ex) {

                System.out.println(ex);
            }
        });

        // EDITAR

        editar.setOnAction(e -> {

            String seleccion =
                lista.getSelectionModel()
                     .getSelectedItem();

            if (seleccion == null) {

                Alert a = new Alert(
                Alert.AlertType.WARNING);

                a.setHeaderText(null);
                a.setContentText ("Selecciona una tarea");
                a.show();
                return;
            }

            String tareaReal =
                seleccion.split("\n")[1]
                          .replace("📝 ", "");

            TextInputDialog dialog =
                new TextInputDialog(
                    tareaReal
                );

            dialog.setTitle ("Editar tarea");
            dialog.setHeaderText ("Modificar tarea");
            dialog.setContentText ("Nuevo texto:");
            dialog.showAndWait().ifPresent(nueva -> {

                try {

                    Connection con =
                        Conexion.conectar();

                    // ACTUALIZAR TAREA
                    String sql =
                        "UPDATE SYSTEM.TAREAS " +
                        "SET TAREA=? " +
                        "WHERE TAREA=? " +
                        "AND CREADA_POR=?";

                    PreparedStatement ps =
                    con.prepareStatement(sql);
                    ps.setString(1, nueva);
                    ps.setString(2, tareaReal);
                    ps.setString(3, usuario);
                    ps.executeUpdate();

                    // ACTUALIZAR ENTREGAS
                    String sql2 =
                        "UPDATE ENTREGAS " +
                        "SET TAREA=? " +
                        "WHERE TAREA=?";

                    PreparedStatement ps2 =
                        con.prepareStatement(sql2);

                    ps2.setString(1, nueva);

                    ps2.setString(2, tareaReal);

                    ps2.executeUpdate();

                    datos.remove(seleccion);

                    datos.add(
                        seleccion.replace(
                            tareaReal,
                            nueva
                        )
                    );

                    Alert ok =
                        new Alert(
                            Alert.AlertType.INFORMATION
                        );

                    ok.setHeaderText(null);

                    ok.setContentText(
                        "Tarea editada correctamente"
                    );

                    ok.show();

                } catch (Exception ex) {

                    System.out.println(ex);
                }
            });
        });

        // ZONA INFERIOR

        HBox footer =
            new HBox(
                20,
                editar,
                eliminar
            );

        footer.setAlignment(
            Pos.CENTER
        );

        footer.setPadding(
            new Insets(20)
        );

        root.setBottom(footer);

        // VISTA

        Scene scene =
            new Scene(
                root,
                1200,
                700
            );

        Stage stage =
            new Stage();

        stage.setTitle(
            "Tareas creadas"
        );

        stage.setScene(scene);

        stage.show();
    }
}
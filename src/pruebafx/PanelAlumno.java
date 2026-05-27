/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafx;

import conexion.Conexion;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import PruebaFX.PruebaFX;

public class PanelAlumno {

    public static void mostrar(String usuario) {

        BorderPane root = new BorderPane();

        root.setStyle(
            "-fx-background-color:#eef5ff;"
        );

        // ENCABEZADO

        Label lblTitulo =
            new Label();
        
        Label lblDni =
            new Label();

        Label reloj =
            new Label();

        lblTitulo.setStyle(
            "-fx-text-fill:white;" +
            "-fx-font-size:24px;" +
            "-fx-font-weight:bold;"
        );

        lblDni.setStyle(
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;"
        );

        reloj.setStyle(
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;"
        );

        // DNI

        try {

            Connection con =
                Conexion.conectar();

            PreparedStatement ps =
                con.prepareStatement(
                    "SELECT DNI FROM USUARIOS WHERE USUARIO=?"
                );

            ps.setString(1, usuario);

            ResultSet rs =
                ps.executeQuery();

            if (rs.next()) {

                lblTitulo.setText(
                    "🎓 ALUMNO: " + usuario
                );

                lblDni.setText(
                    "🪪 DNI: "
                    + rs.getString("DNI")
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        // RELOJ

        Timeline timeline =
            new Timeline(

                new KeyFrame(
                    Duration.seconds(1),

                    e -> {

                        LocalDateTime ahora =
                            LocalDateTime.now();

                        DateTimeFormatter f =
                            DateTimeFormatter.ofPattern(
                                "dd/MM/yyyy HH:mm:ss"
                            );

                        reloj.setText(
                            "🕒 "
                            + ahora.format(f)
                        );
                    }
                )
            );

        timeline.setCycleCount(
            Timeline.INDEFINITE
        );

        timeline.play();

        Region espacio =
            new Region();

        HBox.setHgrow(
            espacio,
            Priority.ALWAYS
        );

        VBox datosUsuario =
            new VBox(
                5,
                lblTitulo,
                lblDni
            );

        HBox header =
            new HBox(
                20,
                datosUsuario,
                espacio,
                reloj
            );

        header.setPadding(
            new Insets(20)
        );

        header.setAlignment(
            Pos.CENTER_LEFT
        );

        header.setStyle(
            "-fx-background-color:#4da3ff;" +
            "-fx-background-radius:0 0 25 25;"
        );

        root.setTop(header);

        // LISTAS

        ListView<String> listaTareas =
            new ListView<>();

        ListView<String> listaEntregas =
            new ListView<>();

        listaTareas.setStyle(
            "-fx-font-size:15px;"
        );

        listaEntregas.setStyle(
            "-fx-font-size:15px;"
        );

        TareaDAO dao =
            new TareaDAO();

        listaTareas.setItems(
            dao.verTareas()
        );

        // BOTONES

        String estiloAzul =
            "-fx-background-color:#4da3ff;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:15;" +
            "-fx-cursor:hand;";

        String estiloRojo =
            "-fx-background-color:#ff5b5b;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:15;" +
            "-fx-cursor:hand;";

        Button entregar =
            new Button("📤 Entregar tarea");

        Button verEntregas =
            new Button("📦 Ver entregas");

        Button editar =
            new Button("✏ Editar entrega");

        Button eliminar =
            new Button("🗑 Eliminar entrega");

        Button cerrarSesion =
            new Button("🔒 Cerrar sesión");

        entregar.setStyle(estiloAzul);
        verEntregas.setStyle(estiloAzul);
        editar.setStyle(estiloAzul);
        eliminar.setStyle(estiloRojo);
        cerrarSesion.setStyle(estiloRojo);

        entregar.setPrefWidth(320);
        verEntregas.setPrefWidth(320);
        editar.setPrefWidth(320);
        eliminar.setPrefWidth(320);
        cerrarSesion.setPrefWidth(320);

        entregar.setPrefHeight(45);
        verEntregas.setPrefHeight(45);
        editar.setPrefHeight(45);
        eliminar.setPrefHeight(45);
        cerrarSesion.setPrefHeight(50);

        // ENTREGAR

        entregar.setOnAction(e -> {

            String sel =
                listaTareas.getSelectionModel()
                            .getSelectedItem();

            if (sel == null) return;

            FileChooser fc =
                new FileChooser();

            fc.getExtensionFilters().add(

                new FileChooser.ExtensionFilter(
                    "PDF",
                    "*.pdf"
                )
            );

            File file =
                fc.showOpenDialog(null);

            if (file == null) return;

            try {

                Connection con =
                    Conexion.conectar();

                String[] p =
                    sel.split(" - ");

                String asignatura =
                    p[0];

                String tarea =
                    p[1];

                String dni = "";

                PreparedStatement psDni =
                    con.prepareStatement(
                        "SELECT DNI FROM USUARIOS WHERE USUARIO=?"
                    );

                psDni.setString(1, usuario);

                ResultSet rs =
                    psDni.executeQuery();

                if (rs.next()) {

                    dni =
                        rs.getString("DNI");
                }

                PreparedStatement ps =
                    con.prepareStatement(

                        "INSERT INTO ENTREGAS " +

                        "(ALUMNO, DNI, ASIGNATURA, TAREA, ARCHIVO, FECHA_SUBIDA, ESTADO) " +

                        "VALUES (?, ?, ?, ?, ?, SYSDATE, ?)"
                    );

                ps.setString(1, usuario);
                ps.setString(2, dni);
                ps.setString(3, asignatura);
                ps.setString(4, tarea);
                ps.setString(5, file.getAbsolutePath());
                ps.setString(6, "ENTREGADO");

                ps.executeUpdate();

                Alert a =
                    new Alert(
                        Alert.AlertType.INFORMATION
                    );

                a.setHeaderText(null);

                a.setContentText(
                    "✅ Tarea enviada correctamente"
                );

                a.show();

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // VER ENTREGAS

        verEntregas.setOnAction(e -> {

            try {

                Connection con =
                    Conexion.conectar();

                PreparedStatement ps =
                    con.prepareStatement(

                        "SELECT ID, ASIGNATURA, TAREA, ESTADO, NOTA " +

                        "FROM ENTREGAS WHERE ALUMNO=?"
                    );

                ps.setString(1, usuario);

                ResultSet rs =
                    ps.executeQuery();

                ObservableList<String> datos =
                    FXCollections.observableArrayList();

                while (rs.next()) {

                    datos.add(

                        "📄 ID:"
                        + rs.getInt("ID")

                        + " | 📚 "
                        + rs.getString("ASIGNATURA")

                        + " | "
                        + rs.getString("TAREA")

                        + " | 📌 "
                        + rs.getString("ESTADO")

                        + " | ⭐ "
                        + rs.getString("NOTA")
                    );
                }

                listaEntregas.setItems(datos);

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // EDITAR ENTREGA

        editar.setOnAction(e -> {

            String sel =
                listaEntregas.getSelectionModel()
                              .getSelectedItem();

            if (sel == null) return;

            try {

                int id = Integer.parseInt(

                    sel.split("\\|")[0]
                       .replace("📄 ID:", "")
                       .trim()
                );

                FileChooser fc =
                    new FileChooser();

                fc.getExtensionFilters().add(

                    new FileChooser.ExtensionFilter(
                        "PDF",
                        "*.pdf"
                    )
                );

                File file =
                    fc.showOpenDialog(null);

                if (file == null) return;

                Connection con =
                    Conexion.conectar();

                PreparedStatement ps =
                    con.prepareStatement(

                        "UPDATE ENTREGAS " +

                        "SET ARCHIVO=? " +

                        "WHERE ID=? AND ALUMNO=?"
                    );

                ps.setString(
                    1,
                    file.getAbsolutePath()
                );

                ps.setInt(2, id);

                ps.setString(3, usuario);

                ps.executeUpdate();

                Alert a =
                    new Alert(
                        Alert.AlertType.INFORMATION
                    );

                a.setHeaderText(null);

                a.setContentText(
                    "✅ Entrega actualizada"
                );

                a.show();

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // ELIMINAR ENTREGA

        eliminar.setOnAction(e -> {

            String sel =
                listaEntregas.getSelectionModel()
                              .getSelectedItem();

            if (sel == null) return;

            try {

                int id = Integer.parseInt(

                    sel.split("\\|")[0]
                       .replace("📄 ID:", "")
                       .trim()
                );

                Connection con =
                    Conexion.conectar();

                PreparedStatement ps =
                    con.prepareStatement(

                        "DELETE FROM ENTREGAS " +

                        "WHERE ID=? AND ALUMNO=?"
                    );

                ps.setInt(1, id);

                ps.setString(2, usuario);

                ps.executeUpdate();

                listaEntregas.getItems()
                             .remove(sel);

                Alert a =
                    new Alert(
                        Alert.AlertType.INFORMATION
                    );

                a.setHeaderText(null);

                a.setContentText(
                    "🗑 Entrega eliminada"
                );

                a.show();

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

        // CERRAR SESION

        cerrarSesion.setOnAction(e -> {

            ((Stage)
                cerrarSesion.getScene()
                             .getWindow())
                             .close();

            PruebaFX.volverLogin();
        });

        // PANEL IZQUIERDO

        Label tareasTitulo =
            new Label("📚 TAREAS DISPONIBLES");

        tareasTitulo.setStyle(
            "-fx-font-size:22px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#2c3e50;"
        );

        VBox panelIzq =
            new VBox(
                18,
                tareasTitulo,
                listaTareas,
                entregar
            );

        panelIzq.setPadding(
            new Insets(25)
        );

        panelIzq.setAlignment(
            Pos.TOP_CENTER
        );

        panelIzq.setPrefWidth(650);

        panelIzq.setStyle(
            "-fx-background-color:white;" +
            "-fx-background-radius:25;" +
            "-fx-effect:dropshadow(gaussian,#d8d8d8,15,0,0,3);"
        );

        // PANEL DERECHO

        Label entregasTitulo =
            new Label("📦 MIS ENTREGAS");

        entregasTitulo.setStyle(
            "-fx-font-size:22px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#2c3e50;"
        );

        VBox panelDer =
            new VBox(
                15,
                entregasTitulo,
                listaEntregas,
                verEntregas,
                editar,
                eliminar
            );

        panelDer.setPadding(
            new Insets(25)
        );

        panelDer.setAlignment(
            Pos.TOP_CENTER
        );

        panelDer.setPrefWidth(650);

        panelDer.setStyle(
            "-fx-background-color:white;" +
            "-fx-background-radius:25;" +
            "-fx-effect:dropshadow(gaussian,#d8d8d8,15,0,0,3);"
        );

        // CENTRO

        HBox center =
            new HBox(
                30,
                panelIzq,
                panelDer
            );

        center.setPadding(
            new Insets(30)
        );

        center.setAlignment(
            Pos.CENTER
        );

        root.setCenter(center);

        // ZONA INFERIOR

        HBox footer =
            new HBox(cerrarSesion);

        footer.setAlignment(
            Pos.CENTER
        );

        footer.setPadding(
            new Insets(0,0,25,0)
        );

        root.setBottom(footer);

        // VISTA

        Scene scene =
            new Scene(
                root,
                1450,
                850
            );

        Stage stage =
            new Stage();

        stage.setTitle(
            "Panel Alumno"
        );

        stage.setScene(scene);

        stage.show();
    }
}
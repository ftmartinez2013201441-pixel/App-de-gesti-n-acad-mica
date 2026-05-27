package pruebafx;

import PruebaFX.PruebaFX;
import conexion.Conexion;
import java.sql.*;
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
import javafx.stage.Stage;
import javafx.util.Duration;

public class PanelAdmin {

    public static void mostrar(String usuario) {

        BorderPane root = new BorderPane();

        root.setStyle(
            "-fx-background-color:#eef5ff;"
        );

        // ENCABEZADO

        Label titulo = new Label();
        Label reloj = new Label();

        titulo.setStyle(
            "-fx-font-size:24px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:white;"
        );

        reloj.setStyle(
            "-fx-font-size:15px;" +
            "-fx-text-fill:white;"
        );

        Region espacio = new Region();

        HBox.setHgrow(
            espacio,
            Priority.ALWAYS
        );

        HBox header = new HBox(
            20,
            titulo,
            espacio,
            reloj
        );

        header.setPadding(
            new Insets(18)
        );

        header.setAlignment(
            Pos.CENTER_LEFT
        );

        header.setStyle(
            "-fx-background-color:#4da3ff;" +
            "-fx-background-radius:0 0 25 25;"
        );

        Timeline timeline = new Timeline(

            new KeyFrame(Duration.seconds(1), e -> {

                LocalDateTime ahora =
                    LocalDateTime.now();

                DateTimeFormatter f =
                    DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy HH:mm:ss"
                    );

                reloj.setText(
                    "🕒 " + ahora.format(f)
                );
            })
        );

        timeline.setCycleCount(
            Timeline.INDEFINITE
        );

        timeline.play();

        try {

            Connection con =
                Conexion.conectar();

            PreparedStatement ps =
                con.prepareStatement(
                    "SELECT USUARIO, DNI FROM USUARIOS WHERE USUARIO=?"
                );

            ps.setString(1, usuario);

            ResultSet rs =
                ps.executeQuery();

            if (rs.next()) {

                titulo.setText(
                    "👨‍🏫 ADMIN: "
                    + rs.getString("USUARIO")
                    + " | DNI: "
                    + rs.getString("DNI")
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        root.setTop(header);

        // PANEL CENTRAL

        VBox panelCentral =
            new VBox(25);

        panelCentral.setAlignment(
            Pos.TOP_CENTER
        );

        panelCentral.setPadding(
            new Insets(35)
        );

        panelCentral.setMaxWidth(650);

        panelCentral.setStyle(
            "-fx-background-color:white;" +
            "-fx-background-radius:25;" +
            "-fx-effect:dropshadow(gaussian,#cfcfcf,18,0,0,5);"
        );

        Label crearTitulo =
            new Label("📚 Gestión de tareas");

        crearTitulo.setStyle(
            "-fx-font-size:26px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#2c3e50;"
        );

        TareaDAO dao =
            new TareaDAO();

        ComboBox<String> asignaturas =
            new ComboBox<>();

        asignaturas.setItems(
            dao.obtenerAsignaturas()
        );

        asignaturas.setPromptText(
            "Selecciona una asignatura"
        );

        asignaturas.setPrefWidth(500);
        asignaturas.setPrefHeight(45);

        TextField tarea =
            new TextField();

        tarea.setPromptText(
            "Escribe la tarea"
        );

        tarea.setPrefWidth(500);
        tarea.setPrefHeight(45);

        DatePicker fechaEntrega =
            new DatePicker();

        fechaEntrega.setPrefWidth(500);
        fechaEntrega.setPrefHeight(45);

        Label mensaje =
            new Label();

        mensaje.setStyle(
            "-fx-text-fill:#27ae60;" +
            "-fx-font-size:15px;"
        );

        // BOTONES

        String estiloBoton =
            "-fx-background-color:#4da3ff;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:16px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:15;" +
            "-fx-cursor:hand;";

        Button agregar =
            new Button("➕ Agregar tarea");

        agregar.setStyle(estiloBoton);

        agregar.setPrefWidth(500);
        agregar.setPrefHeight(50);

        agregar.setOnAction(e -> {

            if (
                asignaturas.getValue() == null ||
                tarea.getText().isEmpty() ||
                fechaEntrega.getValue() == null
            ) {

                mensaje.setText(
                    "⚠ Completa todos los campos"
                );

                return;
            }

            dao.agregarTarea(
                asignaturas.getValue(),
                tarea.getText(),
                fechaEntrega.getValue()
                             .atStartOfDay(),
                usuario
            );

            mensaje.setText(
                "✅ Tarea creada correctamente"
            );

            tarea.clear();

            fechaEntrega.setValue(null);
        });

        // TAREAS RECIBIDAS

        Button recibidas =
            new Button("📥 Tareas recibidas");

        recibidas.setStyle(estiloBoton);

        recibidas.setPrefWidth(500);
        recibidas.setPrefHeight(50);

        recibidas.setOnAction(e -> {

            Stage stage =
                new Stage();

            BorderPane rootRec =
                new BorderPane();

            rootRec.setStyle(
                "-fx-background-color:#eef5ff;"
            );

            // Encabezado

            Label tituloRec =
                new Label(
                    "📥 TAREAS RECIBIDAS"
                );

            tituloRec.setStyle(
                "-fx-font-size:24px;" +
                "-fx-font-weight:bold;" +
                "-fx-text-fill:white;"
            );

            HBox top =
                new HBox(tituloRec);

            top.setPadding(
                new Insets(20)
            );

            top.setAlignment(
                Pos.CENTER_LEFT
            );

            top.setStyle(
                "-fx-background-color:#4da3ff;"
            );

            // LISTA

            ListView<String> lista =
                new ListView<>();

            lista.setStyle(
                "-fx-font-size:15px;"
            );

            ObservableList<String> datos =
                FXCollections.observableArrayList();

            try {

                Connection con =
                    Conexion.conectar();

                PreparedStatement ps =
                    con.prepareStatement(
                        "SELECT ID, ALUMNO, DNI, ASIGNATURA, TAREA, ESTADO, NOTA FROM ENTREGAS"
                    );

                ResultSet rs =
                    ps.executeQuery();

                while (rs.next()) {

                    datos.add(

                        "📄 ID:"
                        + rs.getInt("ID")

                        + " | 👨‍🎓 "
                        + rs.getString("ALUMNO")

                        + " | DNI:"
                        + rs.getString("DNI")

                        + " | 📚 "
                        + rs.getString("ASIGNATURA")

                        + " |  "
                        + rs.getString("TAREA")

                        + " | 📌 "
                        + rs.getString("ESTADO")

                        + " | ⭐ "
                        + rs.getString("NOTA")
                    );
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }

            lista.setItems(datos);

            lista.setPrefWidth(1050);

            // PANEL DERECHO

            VBox right =
                new VBox(18);

            right.setPadding(
                new Insets(25)
            );

            right.setAlignment(
                Pos.TOP_CENTER
            );

            right.setPrefWidth(270);

            right.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:20 0 0 20;" +
                "-fx-effect:dropshadow(gaussian,#d6d6d6,10,0,0,3);"
            );

            Label acciones =
                new Label("⚙ Opciones");

            acciones.setStyle(
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
            );

            TextField nota =
                new TextField();

            nota.setPromptText(
                "Nota (0-10)"
            );

            nota.setPrefHeight(45);

            Button calificar =
                new Button("⭐ Calificar");

            Button abrir =
                new Button("📂 Abrir PDF");

            Button eliminar =
                new Button("🗑 Eliminar");

            Button volver =
                new Button("⬅ Volver");

            calificar.setStyle(estiloBoton);
            abrir.setStyle(estiloBoton);
            volver.setStyle(estiloBoton);

            eliminar.setStyle(
                "-fx-background-color:#ff5b5b;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:15;"
            );

            calificar.setPrefWidth(210);
            abrir.setPrefWidth(210);
            eliminar.setPrefWidth(210);
            volver.setPrefWidth(210);

            calificar.setPrefHeight(45);
            abrir.setPrefHeight(45);
            eliminar.setPrefHeight(45);
            volver.setPrefHeight(45);

            // CALIFICAR

            calificar.setOnAction(ev -> {

                String sel =
                    lista.getSelectionModel()
                         .getSelectedItem();

                if (sel == null) return;

                int id = Integer.parseInt(
                    sel.split("\\|")[0]
                       .replace("📄 ID:", "")
                       .trim()
                );

                try {

                    Connection con =
                        Conexion.conectar();

                    PreparedStatement ps =
                        con.prepareStatement(
                            "UPDATE ENTREGAS SET NOTA=?, ESTADO='CORREGIDO' WHERE ID=?"
                        );

                    ps.setString(
                        1,
                        nota.getText()
                    );

                    ps.setInt(2, id);

                    ps.executeUpdate();

                    Alert a =
                        new Alert(
                            Alert.AlertType.INFORMATION
                        );

                    a.setHeaderText(null);

                    a.setContentText(
                        "Tarea calificada correctamente"
                    );

                    a.show();

                } catch (Exception ex) {

                    ex.printStackTrace();
                }
            });

            // ABRIR PDF

            abrir.setOnAction(ev -> {

                String sel =
                    lista.getSelectionModel()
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
                            "SELECT ARCHIVO FROM ENTREGAS WHERE ID=?"
                        );

                    ps.setInt(1, id);

                    ResultSet rs =
                        ps.executeQuery();

                    if (rs.next()) {

                        java.awt.Desktop
                            .getDesktop()
                            .open(
                                new java.io.File(
                                    rs.getString("ARCHIVO")
                                )
                            );
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();
                }
            });

            // ELIMINAR

            eliminar.setOnAction(ev -> {

                String sel =
                    lista.getSelectionModel()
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
                            "DELETE FROM ENTREGAS WHERE ID=?"
                        );

                    ps.setInt(1, id);

                    ps.executeUpdate();

                    datos.remove(sel);

                    Alert a =
                        new Alert(
                            Alert.AlertType.INFORMATION
                        );

                    a.setHeaderText(null);

                    a.setContentText(
                        "Entrega eliminada correctamente"
                    );

                    a.show();

                } catch (Exception ex) {

                    ex.printStackTrace();
                }
            });

            // VOLVER

            volver.setOnAction(ev -> {

                stage.close();
            });

            right.getChildren().addAll(

                acciones,
                nota,
                calificar,
                abrir,
                eliminar,
                volver
            );

            rootRec.setTop(top);
            rootRec.setCenter(lista);
            rootRec.setRight(right);

            Scene scene =
                new Scene(
                    rootRec,
                    1450,
                    850
                );

            stage.setScene(scene);

            stage.setTitle(
                "Tareas recibidas"
            );

            stage.show();
        });

        // TAREAS CREADAS

        Button creadas =
            new Button("📝 Tareas creadas");

        creadas.setStyle(estiloBoton);

        creadas.setPrefWidth(500);
        creadas.setPrefHeight(50);

        creadas.setOnAction(e -> {

            TareasCreadas.mostrar(usuario);
        });

        // CERRAR SESION

        Button cerrarSesion =
            new Button("🔒 Cerrar sesión");

        cerrarSesion.setStyle(
            "-fx-background-color:#ff5b5b;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:16px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:15;"
        );

        cerrarSesion.setPrefWidth(500);
        cerrarSesion.setPrefHeight(50);

        cerrarSesion.setOnAction(e -> {

            ((Stage)
                cerrarSesion.getScene()
                             .getWindow())
                             .close();

            PruebaFX.volverLogin();
        });

        panelCentral.getChildren().addAll(

            crearTitulo,
            asignaturas,
            tarea,
            fechaEntrega,
            agregar,
            recibidas,
            creadas,
            cerrarSesion,
            mensaje
        );

        StackPane centro =
            new StackPane(panelCentral);

        centro.setPadding(
            new Insets(35)
        );

        root.setCenter(centro);

        Scene scene =
            new Scene(
                root,
                1450,
                850
            );

        Stage stage =
            new Stage();

        stage.setTitle(
            "Panel Admin"
        );

        stage.setScene(scene);

        stage.show();
    }
}
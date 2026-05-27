package PruebaFX;

import dao.UsuarioDAO;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import pruebafx.PanelAdmin;
import pruebafx.PanelAlumno;

public class PruebaFX extends Application {

    private static Stage loginStage;

    @Override
    public void start(Stage stage) {

        loginStage = stage;

        // FONDO PRINCIPAL

        BorderPane root =
            new BorderPane();

        root.setStyle(
            "-fx-background-color:linear-gradient(to bottom right,"
            + "#dbeeff,"
            + "#eef7ff);"
        );

        // PANEL DE LOGIN

        VBox card =
            new VBox(20);

        card.setAlignment(Pos.CENTER);

        card.setPadding(
            new Insets(40)
        );

        card.setMaxWidth(420);

        card.setStyle(

            "-fx-background-color:white;" +

            "-fx-background-radius:25;" +

            "-fx-border-radius:25;"
        );

        card.setEffect(

            new DropShadow(
                25,
                Color.rgb(0,0,0,0.15)
            )
        );

        // ICONO

        Label icono =
            new Label("🎓");

        icono.setStyle(
            "-fx-font-size:60px;"
        );

        // TITULO

        Label titulo = new Label(
            "IES Avellaneda"
            );

        titulo.setStyle(

            "-fx-font-size:30px;" +
            "-fx-font-weight:bold;" +
            "-fx-text-fill:#2196F3;"
        );

        Label subtitulo = new Label(
                "Inicia sesión para continuar"
            );

        subtitulo.setStyle(

            "-fx-font-size:14px;" +
            "-fx-text-fill:#777;"
        );

        // DATOS DE ENTRADA

        TextField usuario = new TextField();

        usuario.setPromptText(
            "Usuario"
        );

        usuario.setPrefHeight(45);

        usuario.setStyle(

            "-fx-background-radius:12;" +
            "-fx-border-radius:12;" +
            "-fx-border-color:#d0dce7;" +
            "-fx-font-size:14px;"
        );

        PasswordField password =
            new PasswordField();

        password.setPromptText(
            "Contraseña"
        );

        password.setPrefHeight(45);

        password.setStyle(

            "-fx-background-radius:12;" +
            "-fx-border-radius:12;" +
            "-fx-border-color:#d0dce7;" +
            "-fx-font-size:14px;"
        );

        // MENSAJE

        Label mensaje =
            new Label();

        mensaje.setStyle(

            "-fx-text-fill:#e53935;" +
            "-fx-font-size:13px;"
        );

        // BOTON LOGIN

        Button entrar =
            new Button(
                "INICIAR SESIÓN"
            );

        entrar.setPrefWidth(250);

        entrar.setPrefHeight(45);

        entrar.setStyle(

            "-fx-background-color:#42a5f5;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:15;"
        );

        // EFECTO DEL CURSOR
        entrar.setOnMouseEntered(e -> {

            entrar.setStyle(

                "-fx-background-color:#2196F3;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:15;"
            );
        });

        entrar.setOnMouseExited(e -> {

            entrar.setStyle(

                "-fx-background-color:#42a5f5;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:15;"
            );
        });

        // LOGIN

        entrar.setOnAction(e -> {

            UsuarioDAO dao =
                new UsuarioDAO();

            String tipo =
                dao.login(
                    usuario.getText(),
                    password.getText()
                );

            if (tipo != null) {

                loginStage.close();

                if (tipo.equals("admin")) {

                    PanelAdmin.mostrar(
                        usuario.getText()
                    );

                } else {

                    PanelAlumno.mostrar(
                        usuario.getText()
                    );
                }

            } else {

                mensaje.setText(
                    "❌ Usuario o contraseña incorrectos"
                );
            }
        });

        // ENTER PARA LOGIN
        password.setOnAction(e -> {
            entrar.fire();
        });

        // ZONA INFERIOR

        Label footer =
            new Label(
                "Sistema académico • Demo"
            );

        footer.setStyle(
            "-fx-text-fill:#999;" +
            "-fx-font-size:12px;"
        );

        //

        card.getChildren().addAll(

            icono, titulo, subtitulo, usuario, password, entrar, mensaje, footer
        );

        // CENTRO

        StackPane center =
            new StackPane(card);

        center.setPadding(
            new Insets(40)
        );

        root.setCenter(center);

        // Vista

        Scene scene =
            new Scene(
                root,
                1400,
                850
            );

        stage.setTitle(
            "Aula Virtual"
        );

        stage.setScene(scene);

        stage.show();
    }

    // VOLVER LOGIN

    public static void volverLogin() {

        Stage stage =
            new Stage();

        new PruebaFX().start(stage);
    }

    public static void main(String[] args) {

        launch();
    }
}
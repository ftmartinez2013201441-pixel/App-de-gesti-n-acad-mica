/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafx;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaModulo {

    public static void mostrar(String asignatura) {

        // TITULO
        Label titulo = new Label("Módulo: " + asignatura);

        // CAMPO TAREA
        TextField tarea = new TextField();
        tarea.setPromptText("Escribe la tarea");

        // FECHA ENTREGA
        DatePicker fecha = new DatePicker();

        // BOTON
        Button guardar = new Button("Guardar tarea");

        // MENSAJE
        Label mensaje = new Label();

        // EVENTO BOTON
        guardar.setOnAction(e -> {

            try {

                Connection con = Conexion.conectar();

                String sql =
                    "INSERT INTO SYSTEM.TAREAS " +
                    "(ASIGNATURA, TAREA, FECHA_ENTREGA) " +
                    "VALUES (?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, asignatura);
                ps.setString(2, tarea.getText());
                ps.setDate(
                    3,
                    java.sql.Date.valueOf(fecha.getValue())
                );

                ps.executeUpdate();
                mensaje.setText("Tarea guardada");
                tarea.clear();

            } catch (Exception ex) {
                mensaje.setText("Error");
                System.out.println(ex);
            }
        });

        VBox root = new VBox(15);

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
            titulo,
            tarea,
            fecha,
            guardar,
            mensaje
        );

        Scene scene = new Scene(root, 400, 350);
        Stage stage = new Stage();
        stage.setTitle(asignatura);
        stage.setScene(scene);
        stage.show();
    }
}
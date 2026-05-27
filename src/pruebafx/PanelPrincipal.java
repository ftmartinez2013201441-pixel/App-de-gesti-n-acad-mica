/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package pruebafx;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PanelPrincipal {

    public static void mostrar(String nombreUsuario) {

        Stage ventana = new Stage();

        Label titulo = new Label("PANEL PRINCIPAL");

        Label usuario = new Label("Bienvenido " + nombreUsuario);

        ListView<String> lista = new ListView<>();

        lista.getItems().add("Programación");
        lista.getItems().add("Base de Datos");
        lista.getItems().add("Entornos");
        lista.getItems().add("Sistemas");

        TextField nuevaTarea = new TextField();

        nuevaTarea.setPromptText("Escribe una tarea");

        Button agregar = new Button("Agregar tarea");

        Button eliminar = new Button("Eliminar tarea");

        Label tarea = new Label("");

        agregar.setOnAction(e -> {

    String texto = nuevaTarea.getText();

    if (!texto.isEmpty()) {

        lista.getItems().add(texto);

        nuevaTarea.clear();

        tarea.setText("Tarea agregada");

    } else {

        tarea.setText("Escribe una tarea");
    }
});

eliminar.setOnAction(e -> {

    String seleccion = lista.getSelectionModel().getSelectedItem();

    if (seleccion != null) {

        lista.getItems().remove(seleccion);

        tarea.setText("Tarea eliminada");

    } else {

        tarea.setText("Selecciona una tarea");
    }
});

        VBox root = new VBox(15);

        root.getChildren().addAll(
        titulo,
        usuario,
        lista,
        nuevaTarea,
        agregar,
        eliminar,
        tarea
);

        Scene scene = new Scene(root, 400, 400);

        ventana.setTitle("Gestor de tareas");
        ventana.setScene(scene);
        ventana.show();
    }
}
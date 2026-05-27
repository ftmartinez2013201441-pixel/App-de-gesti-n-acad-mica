/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafx;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TareaDAO {

    // =====================================================
    // OBTENER ASIGNATURAS
    // =====================================================

    public ObservableList<String> obtenerAsignaturas() {

        ObservableList<String> lista =
            FXCollections.observableArrayList();

        try {

            Connection con =
                Conexion.conectar();

            String sql =
                "SELECT NOMBRE " +
                "FROM SYSTEM.ASIGNATURAS " +
                "ORDER BY NOMBRE";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                lista.add(
                    rs.getString("NOMBRE")
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Error asignaturas: " + e
            );
        }

        return lista;
    }

    // =====================================================
    // AGREGAR TAREA
    // =====================================================

    public void agregarTarea(

        String asignatura,
        String tarea,
        LocalDateTime fechaEntrega,
        String creador
    ) {

        try {

            Connection con =
                Conexion.conectar();

            String sql =

                "INSERT INTO SYSTEM.TAREAS " +

                "(ASIGNATURA, TAREA, " +

                "FECHA_ENTREGA, CREADA_POR) " +

                "VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, asignatura);

            ps.setString(2, tarea);

            // FECHA
            if (fechaEntrega != null) {

                ps.setDate(
                    3,
                    Date.valueOf(
                        fechaEntrega.toLocalDate()
                    )
                );

            } else {

                ps.setNull(
                    3,
                    java.sql.Types.DATE
                );
            }

            ps.setString(4, creador);

            ps.executeUpdate();

            System.out.println(
                "Tarea agregada correctamente"
            );

        } catch (Exception e) {

            System.out.println(
                "Error tarea: " + e
            );
        }
    }

    // =====================================================
    // VER TAREAS
    // =====================================================

    public ObservableList<String> verTareas() {

        ObservableList<String> lista =
            FXCollections.observableArrayList();

        try {

            Connection con =
                Conexion.conectar();

            String sql =

                "SELECT ASIGNATURA, " +
                "TAREA, " +
                "FECHA_ENTREGA " +
                "FROM SYSTEM.TAREAS " +
                "ORDER BY FECHA_ENTREGA";

            PreparedStatement ps =
                con.prepareStatement(sql);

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

                lista.add(

                    "📘 " + asignatura +
                    " - 📝 " + tarea +
                    " - 📅 " + fecha
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Error ver tareas: " + e
            );
        }

        return lista;
    }
}
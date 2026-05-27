/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    // LOGIN

    public String login(
        String usuario,
        String contraseña
    ) {

        try {

            Connection con =
                Conexion.conectar();

            String sql =

                "SELECT TIPO " +

                "FROM SYSTEM.USUARIOS " +

                "WHERE USUARIO=? " +

                "AND \"CONTRASEÑA\"=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(
                1,
                usuario.trim()
            );

            ps.setString(
                2,
                contraseña.trim()
            );

            ResultSet rs =
                ps.executeQuery();

            if (rs.next()) {

                return rs.getString("TIPO");
            }

        } catch (Exception e) {

            System.out.println(
                "Error login: " + e
            );
        }

        return null;
    }

    // MOSTRAR USUARIOS

    public void mostrarUsuarios() {

        try {

            Connection con =
                Conexion.conectar();

            String sql =

                "SELECT USUARIO, TIPO " +

                "FROM SYSTEM.USUARIOS";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs =
                ps.executeQuery();

            System.out.println(
                "\n========= USUARIOS ========="
            );

            while (rs.next()) {

                System.out.println(

                    "Usuario: "
                    + rs.getString("USUARIO")

                    + " | Tipo: "
                    + rs.getString("TIPO")
                );
            }

            System.out.println(
                "============================\n"
            );

        } catch (Exception e) {

            System.out.println(
                "Error consulta: " + e
            );
        }
    }
}
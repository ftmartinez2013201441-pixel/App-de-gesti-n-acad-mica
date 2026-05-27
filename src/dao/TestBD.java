/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestBD {

    public static void main(String[] args) {

        try {

            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM SYSTEM.USUARIOS";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("=== DATOS REALES DE LA BD ===");

            while (rs.next()) {

                System.out.println(
                    "USUARIO: " + rs.getString("USUARIO") +
                    " | PASS: " + rs.getString("CONTRASEÑA") +
                    " | TIPO: " + rs.getString("TIPO")
                );
            }

        } catch (Exception e) {
            System.out.println("ERROR: " + e);
        }
    }
}

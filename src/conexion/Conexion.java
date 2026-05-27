/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
public class Conexion {

    public static Connection conectar() {
        Connection conn = null;

        try {
            Class.forName("oracle.jdbc.OracleDriver");

            String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
            String user = "SYSTEM";
            String pass = "123456";

            conn = DriverManager.getConnection(url, user, pass);
            conn.setAutoCommit(true);
            System.out.println("Conectado");

        } catch (Exception e) {
            System.out.println("Error conexión: " + e);
        }

        return conn;
    }
}


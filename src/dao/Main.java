/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dao.UsuarioDAO;

public class Main {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        String resultado = dao.login("alba", "1234");

        if (resultado != null) {
            System.out.println("Login correcto: " + resultado);
        } else {
            System.out.println("Login incorrecto");
        }

        dao.mostrarUsuarios();
    }
}
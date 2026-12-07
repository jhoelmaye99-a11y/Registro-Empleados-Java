/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jhoel
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public Connection conectar() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/empresa";
            String usuario = "root";
            String password = "";

            con = DriverManager.getConnection(
                    url,
                    usuario,
                    password);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return con;
    }
}
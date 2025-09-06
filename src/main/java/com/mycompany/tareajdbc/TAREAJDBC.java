/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareajdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Estudiante
 */
public class TAREAJDBC {

    public static void main(String[] args) {
            String url = "jdbc:mysql://relational.fel.cvut.cz:3306/financial"
                    + "?useSSL=false&serverTimezone=UTC";

            String user = "guest";
            String password = "ctu-relational";

            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                System.out.println("Conexión exitosa a CTU Prague DB");

                
                java.sql.Statement s = conn.createStatement();
                ResultSet r = s.executeQuery("SELECT * FROM district WHERE 1<10 AND A2 like ('C%')");              //DES+          SELECT * FROM + ;                           //SHOW TABLES lista todas las tablas del schema
                //ResultSet r = s.executeQuery("DESC client;"); //DESC nombre_tabla describe todas las columnas de la tabla
                //ResultSet r = s.executeQuery("DESC account;");

                //ResultSet r = s.executeQuery("SELECT * FROM client;");

                
                while (r.next()) {
                    int A12 = 2;
                    System.out.println(r.getString(A12)); //(r.getString("A2")) + (r.getInt("A4"))
                }
               
            } catch (SQLException ex) {
                Logger.getLogger(TAREAJDBC.class.getName()).log(Level.SEVERE, null, ex);//r.getString(1) 
            }

        }
}
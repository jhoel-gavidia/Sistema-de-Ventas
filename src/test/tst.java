/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import conexion.conMySql;
import java.sql.Connection;

public class tst {

    public static void main(String[] args) {
        try {
            Connection cn = conMySql.getInstance().getConection();

            if (cn != null) {
                System.out.println("Conexion Establecida");
            } else {
                System.out.println("error");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}

package prueba;

import conexion.conMySql;
import java.sql.Connection;

public class test {

    public static void main(String[] args) {
        try {
            Connection cn = conMySql.getInstance().getConection();

            if (cn != null) {
                System.out.println("CONEXION ESTABLECIDA");
            } else {
                System.out.println("ERROR AL CONECTARSE");
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e);
        }
    }

}

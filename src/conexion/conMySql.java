package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class conMySql {

    static conMySql instance;
    Connection conection;

    public conMySql() throws Exception {
        String url = "jdbc:mysql://localhost:3306/ventasjhoel";
        Class.forName("com.mysql.jdbc.Driver");
        conection = DriverManager.getConnection(url, "root", "");
    }

    public static conMySql getInstance() throws Exception {
        if (instance == null) {
            instance = new conMySql();
        }
        return instance;
    }

    public Connection getConection() {
        return conection;
    }

    @Override
    protected void finalize() throws Throwable {
        conection = null;
        conection.close();
        super.finalize(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    

}

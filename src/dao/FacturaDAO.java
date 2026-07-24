package dao;

import interfaz.ventaInterface;
import java.sql.ResultSet;
import to.FacturaTO;
import conexion.conMySql;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.Connection;

public class FacturaDAO implements ventaInterface<FacturaTO>{

    @Override
    public ResultSet buscar(Object objObject) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insert(FacturaTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        
        String sql = "CALL SP_INSERT_FACTURA(?,?,?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        
        cs.setInt(1, objObjeto.getId_cliente());
        cs.setInt(2, objObjeto.getId_empleado());
        cs.setDouble(3, objObjeto.getStot_fact());
        cs.setDouble(4, objObjeto.getIgv_fact());
        cs.setDouble(5, objObjeto.getTota_fact());
        
        cs.execute();
    }
    
    public int obtenerIdFactura () throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "SELECT * FROM FACTURA";
        PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        ResultSet rs = ps.executeQuery();  
        rs.last();
        return rs.getInt(1);
    }

    @Override
    public void update(FacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(FacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

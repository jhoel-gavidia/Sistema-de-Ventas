package dao;

import interfaz.ventaInterface;
import java.sql.ResultSet;
import to.DetalleFacturaTO;
import java.sql.Connection;
import java.sql.CallableStatement;
import conexion.conMySql;

public class DetalleFacturaDAO implements ventaInterface<DetalleFacturaTO>{

    @Override
    public ResultSet buscar(Object objObject) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void insert(DetalleFacturaTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_INSERT_DETALLE_FACTURA(?,?,?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        
        cs.setInt(1, objObjeto.getId_factura());
        cs.setInt(2, objObjeto.getId_producto());
        cs.setDouble(3, objObjeto.getPrec_prod());
        cs.setInt(4, objObjeto.getCantidad());
        cs.setDouble(5, objObjeto.getImporte());
        
        cs.execute();
    }

    @Override
    public void update(DetalleFacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(DetalleFacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

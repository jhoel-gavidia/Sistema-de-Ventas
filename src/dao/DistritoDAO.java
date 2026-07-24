
package dao;

import interfaz.ventaInterface;
import java.sql.ResultSet;
import to.DistritoTO;
import conexion.conMySql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
public class DistritoDAO implements ventaInterface<DistritoTO>{

    @Override
    public ResultSet buscar(Object objObject) throws Exception {
       Connection cn = conMySql.getInstance().getConection();
       String sql = "SELECT * FROM V_DISTRITO WHERE NOMB_DIST LIKE ?";
       String nombre = "%" + objObject + "%";
       
       PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
       ps.setString(1, nombre);
       ResultSet rs = ps.executeQuery();
       return rs;
    }

    @Override
    public void insert(DistritoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_INSERT_DISTRITO(?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        
        cs.setString(1, objObjeto.getNomb_dist());
        cs.setString(2, objObjeto.getObsv_dist());
        cs.execute();
    }

    @Override
    public void update(DistritoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_UPDATE_DISTRITO(?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        
        cs.setInt(1, objObjeto.getId_distrito());
        cs.setString(2, objObjeto.getNomb_dist());
        cs.setString(3, objObjeto.getObsv_dist());
        cs.execute();
    }

    @Override
    public void delete(DistritoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_DELETE_DISTRITO(?)";
        CallableStatement cs = cn.prepareCall(sql);
        
        cs.setInt(1, objObjeto.getId_distrito());
        cs.execute();
    }
    
}

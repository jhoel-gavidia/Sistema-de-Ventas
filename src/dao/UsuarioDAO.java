package dao;

import to.UsuarioTO;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import conexion.conMySql;

public class UsuarioDAO {

    public int consultarAcceso(UsuarioTO objUsuarioTO) throws Exception {
        int xid_perfil = -1;
        String nombre = objUsuarioTO.getNomb_usua();
        String clave = objUsuarioTO.getClav_usua();
        
        Connection cn = conMySql.getInstance().getConection();
        String sql = "SELECT * FROM V_USUARIO";
        PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, 
                ResultSet.CONCUR_READ_ONLY);
        
        ResultSet rs = ps.executeQuery();
        
        while(rs.next()) {
            if(rs.getString(2).equals(objUsuarioTO.getNomb_usua()) && 
                    rs.getString(3).equals(objUsuarioTO.getClav_usua())) {
                xid_perfil = rs.getInt(4);
                rs.last();
            }
        }
        return xid_perfil;
    }
}

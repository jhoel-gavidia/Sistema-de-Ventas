package dao;

import interfaz.ventaInterface;
import java.sql.ResultSet;
import to.ProductoTO;
import java.sql.Connection;
import conexion.conMySql;
import java.io.File;
import java.io.FileInputStream;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import javax.lang.model.util.Types;

public class ProductoDAO implements ventaInterface<ProductoTO> {

    @Override
    public ResultSet buscar(Object objObject) throws Exception {
        Connection cn = conMySql.getInstance().getConection();

        String nombre = "%" + objObject + "%";
        String sql = "SELECT * FROM V_PRODUCTO WHERE NOMB_PROD LIKE ?";
        PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        ps.setString(1, nombre);
        ResultSet rs = ps.executeQuery();
        return rs;
    }

    @Override
    public void insert(ProductoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_INSERT_PRODUCTO(?,?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        cs.setString(1, objObjeto.getNomb_prod());
        cs.setDouble(2, objObjeto.getPrec_prod());
        cs.setString(3, objObjeto.getObsv_prod());
        File objFile = new File(objObjeto.getFoto_prod());
        FileInputStream objFileInputStream = new FileInputStream(objFile);
        cs.setBinaryStream(4, objFileInputStream);
        cs.execute();
    }

    @Override
    public void update(ProductoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_UPDATE_PRODUCTO(?,?,?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        cs.setInt(1, objObjeto.getId_producto());
        cs.setString(2, objObjeto.getNomb_prod());
        cs.setDouble(3, objObjeto.getPrec_prod());
        cs.setString(4, objObjeto.getObsv_prod());

        if (objObjeto.getFoto_prod() == null && objObjeto.getFoto_prod().isEmpty()) {
            cs.setNull(5, java.sql.Types.BLOB);
        } else {
            // 🔹 Si no seleccionó nueva imagen, mantenemos la anterior

            File objFile = new File(objObjeto.getFoto_prod());

            if (!objFile.exists()) {
                throw new Exception("La imagen no existe: " + objObjeto.getFoto_prod());
            }

            try (FileInputStream objFileInputStream = new FileInputStream(objFile)) {
                cs.setBinaryStream(5, objFileInputStream);
            }

        }
        cs.execute();
    }

    @Override
    public void delete(ProductoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_DELETE_PRODUCTO(?)";
        CallableStatement cs = cn.prepareCall(sql);
        cs.setInt(1, objObjeto.getId_producto());
        cs.execute();
    }

}

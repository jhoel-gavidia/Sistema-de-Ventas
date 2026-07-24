package dao;

import interfaz.ventaInterface;
import conexion.conMySql;
import java.io.File;
import java.io.FileInputStream;
import java.sql.ResultSet;
import to.EmpleadoTO;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmpleadoDAO implements ventaInterface<EmpleadoTO> {

    @Override
    public ResultSet buscar(Object objObject) throws Exception {
        Connection cn = conMySql.getInstance().getConection();

        String nombre = "%" + objObject + "%";
        String sql = "SELECT * FROM V_EMPLEADO WHERE APAT_EMPL LIKE ?";
        PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        ps.setString(1, nombre);
        ResultSet rs = ps.executeQuery();
        return rs;
    }

    @Override
    public void insert(EmpleadoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_INSERT_EMPLEADO(?,?,?,?,?,?,?,?,?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        cs.setString(1, objObjeto.getNomb_empl());
        cs.setString(2, objObjeto.getApat_empl());
        cs.setString(3, objObjeto.getAmat_empl());
        cs.setString(4, objObjeto.getSexo_empl());
        cs.setString(5, objObjeto.getDire_empl());
        cs.setInt(6, objObjeto.getXid_distrito());
        cs.setString(7, objObjeto.getTelf_empl());
        cs.setString(8, objObjeto.getCelu_empl());
        cs.setString(9, objObjeto.getEmai_empl());
        cs.setString(10, objObjeto.getObsv_empl());

        File objFile = new File(objObjeto.getFoto_empl());
        FileInputStream objFileInputStream = new FileInputStream(objFile);
        cs.setBinaryStream(11, objFileInputStream);

        cs.execute();
    }

    @Override
    public void update(EmpleadoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();

        String sql = "CALL SP_UPDATE_EMPLEADO(?,?,?,?,?,?,?,?,?,?,?,?)";
        CallableStatement cs = cn.prepareCall(sql);
        cs.setInt(1, objObjeto.getId_empleado());
        cs.setString(2, objObjeto.getNomb_empl());
        cs.setString(3, objObjeto.getApat_empl());
        cs.setString(4, objObjeto.getAmat_empl());
        cs.setString(5, objObjeto.getSexo_empl());
        cs.setString(6, objObjeto.getDire_empl());
        cs.setInt(7, objObjeto.getXid_distrito());
        cs.setString(8, objObjeto.getTelf_empl());
        cs.setString(9, objObjeto.getCelu_empl());
        cs.setString(10, objObjeto.getEmai_empl());
        cs.setString(11, objObjeto.getObsv_empl());

        if (objObjeto.getFoto_empl() != null && !objObjeto.getFoto_empl().isEmpty()) {
            File objFile = new File(objObjeto.getFoto_empl());
            FileInputStream objFileInputStream = new FileInputStream(objFile);
            cs.setBinaryStream(12, objFileInputStream);
        } else {
            cs.setNull(12, java.sql.Types.BLOB);
        }

        cs.execute();
    }

    @Override
    public void delete(EmpleadoTO objObjeto) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        String sql = "CALL SP_DELETE_EMPLEADO(?)";
        CallableStatement cs = cn.prepareCall(sql);
        cs.setInt(1, objObjeto.getId_empleado());
        cs.execute();
    }

}

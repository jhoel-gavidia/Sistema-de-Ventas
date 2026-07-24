/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import interfaz.ventaInterface;
import java.sql.ResultSet;
import to.HFacturaTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import conexion.conMySql;
/**
 *
 * @author JHOEL
 */
public class HFacturaDAO implements ventaInterface<HFacturaTO>{

    @Override
    public ResultSet buscar(Object objObject) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        
        String sql = "SELECT * FROM V_AUDITORIA_FACTURA";
        PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        ResultSet rs = ps.executeQuery();
        return rs;
    }
    
    public ResultSet ObtenerporFecha(Object objObjeto1, Object objObjeto2) throws Exception {
        Connection cn = conMySql.getInstance().getConection();
        
        String fechaInicio = objObjeto1.toString();
        String fechaFin = objObjeto2.toString();
        
        String sql = "SELECT * FROM V_AUDITORIA_FACTURA WHERE DATE(FECH_FACT) BETWEEN ? AND ?;";
        PreparedStatement ps = cn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        ps.setString(1, fechaInicio);
        ps.setString(2, fechaFin);
        ResultSet rs = ps.executeQuery();
        return rs;
    }
    @Override
    public void insert(HFacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(HFacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(HFacturaTO objObjeto) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

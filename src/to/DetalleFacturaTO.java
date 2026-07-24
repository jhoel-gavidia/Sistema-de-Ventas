/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package to;

/**
 *
 * @author JHOEL
 */
public class DetalleFacturaTO {

    int id_factura;
    int id_producto;
    double prec_prod;
    int cantidad;
    double importe;

    public DetalleFacturaTO() {
    }

    public DetalleFacturaTO(int id_factura, int id_producto, double prec_prod, int cantidad, double importe) {
        this.id_factura = id_factura;
        this.id_producto = id_producto;
        this.prec_prod = prec_prod;
        this.cantidad = cantidad;
        this.importe = importe;
    }

    public int getId_factura() {
        return id_factura;
    }

    public void setId_factura(int id_factura) {
        this.id_factura = id_factura;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public double getPrec_prod() {
        return prec_prod;
    }

    public void setPrec_prod(double prec_prod) {
        this.prec_prod = prec_prod;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

}

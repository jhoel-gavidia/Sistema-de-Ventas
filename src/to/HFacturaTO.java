
package to;

public class HFacturaTO {
    int id_factura;
    String fech_fact;
    int id_cliente;
    int id_empleado;
    double stot_fact;
    double igv_fact;
    double tota_fact;
    String obsv_fact;
    short esta_fact;
    String transa;
    String usuario;
    String fechahora;

    public int getId_factura() {
        return id_factura;
    }

    public void setId_factura(int id_factura) {
        this.id_factura = id_factura;
    }

    public String getFech_fact() {
        return fech_fact;
    }

    public void setFech_fact(String fech_fact) {
        this.fech_fact = fech_fact;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public double getStot_fact() {
        return stot_fact;
    }

    public void setStot_fact(double stot_fact) {
        this.stot_fact = stot_fact;
    }

    public double getIgv_fact() {
        return igv_fact;
    }

    public void setIgv_fact(double igv_fact) {
        this.igv_fact = igv_fact;
    }

    public double getTota_fact() {
        return tota_fact;
    }

    public void setTota_fact(double tota_fact) {
        this.tota_fact = tota_fact;
    }

    public String getObsv_fact() {
        return obsv_fact;
    }

    public void setObsv_fact(String obsv_fact) {
        this.obsv_fact = obsv_fact;
    }

    public short getEsta_fact() {
        return esta_fact;
    }

    public void setEsta_fact(short esta_fact) {
        this.esta_fact = esta_fact;
    }

    public String getTransa() {
        return transa;
    }

    public void setTransa(String transa) {
        this.transa = transa;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getFechahora() {
        return fechahora;
    }

    public void setFechahora(String fechahora) {
        this.fechahora = fechahora;
    }

    
    
    
}


package to;

public class DistritoTO {
    int id_distrito;
    String nomb_dist;
    String obsv_dist;

    public DistritoTO() {
    }

    public DistritoTO(int id_distrito, String nomb_dist, String obsv_dist) {
        this.id_distrito = id_distrito;
        this.nomb_dist = nomb_dist;
        this.obsv_dist = obsv_dist;
    }

    public int getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(int id_distrito) {
        this.id_distrito = id_distrito;
    }

    public String getNomb_dist() {
        return nomb_dist;
    }

    public void setNomb_dist(String nomb_dist) {
        this.nomb_dist = nomb_dist;
    }

    public String getObsv_dist() {
        return obsv_dist;
    }

    public void setObsv_dist(String obsv_dist) {
        this.obsv_dist = obsv_dist;
    }
    
    
}

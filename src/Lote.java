public class Lote {
    private Integer idPadron;
    private String domicilio;
    private float avaluoxMetro;
    private int superficie;

    public Lote() {
    }

    public Lote(Integer idPadron, String domicilio, float avaluoxMetro, int superficie) {
        this.idPadron = idPadron;
        this.domicilio = domicilio;
        this.avaluoxMetro = avaluoxMetro;
        this.superficie = superficie;
    }

    public Integer getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Integer idPadron) {
        this.idPadron = idPadron;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public float getAvaluoxMetro() {
        return avaluoxMetro;
    }

    public void setAvaluoxMetro(float avaluoxMetro) {
        this.avaluoxMetro = avaluoxMetro;
    }

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    public double valuar (){
        double valuacion;
        valuacion = avaluoxMetro*superficie;
        return valuacion;
    }
}

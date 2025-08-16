public class Escritura {
    private Integer numero;
    private int superficie;
    private String domicilio;

    public Escritura() {
    }

    public Escritura(int superficie, Integer numero, String domicilio) {
        this.superficie = superficie;
        this.numero = numero;
        this.domicilio = domicilio;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
}

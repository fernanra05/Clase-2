public class Registro {
    private float coefAvaluoEdif;
    private String municipio;
    private float tasa;

    public Registro() {
    }

    public Registro(float coefAvaluoEdif, String municipio, float tasa) {
        this.coefAvaluoEdif = coefAvaluoEdif;
        this.municipio = municipio;
        this.tasa = tasa;
    }

    public float getCoefAvaluoEdif() {
        return coefAvaluoEdif;
    }

    public void setCoefAvaluoEdif(float coefAvaluoEdif) {
        this.coefAvaluoEdif = coefAvaluoEdif;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public float getTasa() {
        return tasa;
    }

    public void setTasa(float tasa) {
        this.tasa = tasa;
    }

    public double valuar(){
        System.out.println("Esta valuando");
        return valuar();
    }

    public void emitirBoletos(){

    }


}

public class Main {
    public static void main(String[] args){
        Lote loteDP = new Lote(1, "Rodriguez 273", 100f, 500);
        System.out.println("Se vende lote "+ loteDP.getSuperficie()+ " metros de superficie ubicado en "+ loteDP.getDomicilio());
        System.out.println("Su precio es "+ loteDP.valuar());
    }
}

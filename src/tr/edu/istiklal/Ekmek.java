package tr.edu.istiklal;

public class Ekmek extends Ürün {

    private String ekmekTuru;
    private int gramaj;

    public Ekmek(String ad,double fiyat,String ekmekTuru, int gramaj) {
        super(ad,fiyat);
        this.ekmekTuru=ekmekTuru;
        this.gramaj=gramaj;
    }
    @Override
    public double kdvUygula(){
        return 0;
    }
    @Override
    public String toString() {
        return getAd() + " - " + getFiyat() + " TL | " +
                ekmekTuru + " | " + gramaj + "g";
    }

}

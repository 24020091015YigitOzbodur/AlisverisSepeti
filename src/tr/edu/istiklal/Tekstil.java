package tr.edu.istiklal;

public class Tekstil extends Ürün  {

    private String kumasTuru;
    private String beden;
    private String ureticiFirma;

    public Tekstil(String ad, double fiyat, String kumasTuru, String beden, String ureticiFirma) {

        super(ad, fiyat);
        this.kumasTuru = kumasTuru;
        this.beden = beden;
        this.ureticiFirma = ureticiFirma;
    }
    @Override
    public double kdvUygula() {
        return getFiyat() * 0.10;

    }
    @Override
    public String toString() {
        return getAd() + " - " + getFiyat() + " TL | " +
                kumasTuru + " | " + beden + " | " + ureticiFirma;
    }

}

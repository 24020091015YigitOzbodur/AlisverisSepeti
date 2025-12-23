package tr.edu.istiklal;

public class CepTelefonu extends Ürün {


    private String marka;
    private String model;
    public CepTelefonu(String ad, double fiyat, String marka, String model) {
        super(ad, fiyat);
        this.marka = marka;
        this.model = model;
    }

    @Override
    public double kdvUygula() {
        return getFiyat() * 0.18;
    }
    @Override
    public String toString() {
        return getAd() + " - " + getFiyat() + " TL | " +
                marka + " " + model;
    }

}

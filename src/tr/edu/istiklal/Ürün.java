package tr.edu.istiklal;

public abstract class Ürün {


    private String ad;
    private double fiyat;

    public Ürün(String ad, double fiyat) {
        this.ad = ad;
        this.fiyat = fiyat;
    }

    public String getAd() {
        return ad;
    }
    public double getFiyat() {
        return fiyat;
    }
    public double kdvUygula() {
        return fiyat * 0.20;
    }
    @Override
    public String toString() {
        return ad + " (" + fiyat + " TL)";
    }
}

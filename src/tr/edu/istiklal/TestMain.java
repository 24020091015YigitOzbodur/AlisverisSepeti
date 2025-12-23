package tr.edu.istiklal;

public class TestMain {
    public static void main(String[] args) {

        Ürün[] sepet = new Ürün[3];

        sepet[0] = new Tekstil("Tişört", 500, "Pamuk", "M", "defakto");
        sepet[1] = new CepTelefonu("Telefon", 20000, "Apple", "iPhone 15");
        sepet[2] = new Ekmek("Ekmek", 10, "somon", 200);

        double toplamKdv = 0;

        for (int i = 0; i < sepet.length; i++) {
            toplamKdv += sepet[i].kdvUygula();
        }

        System.out.println("Toplam KDV: " + toplamKdv + " TL");
    }


}

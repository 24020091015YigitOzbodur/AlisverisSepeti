package tr.edu.istiklal;

import javax.swing.*;
import java.util.ArrayList;

public class UIsepet extends JFrame {
    private JComboBox cmbKategori;
    private JPanel panel1;
    private JComboBox cmbUrunler;
    private JButton btnEkle;
    private JList listSepet;
    private JLabel lblToplam;
    private JButton btnSil;
    private JButton btnSatinAl;

    private final DefaultListModel<String> listModel= new DefaultListModel<>();
    private final ArrayList<Ürün> sepet=new ArrayList<>();

    public UIsepet() {
        setTitle("Sepet Uygulaması");

        setContentPane(panel1);

        setSize(500, 450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        listSepet.setModel(listModel);

        cmbKategori.addItem("Ürünler");
        cmbKategori.addItem("Tekstil");
        cmbKategori.addItem("Cep Telefonu");
        cmbKategori.addItem("Ekmek");
        cmbKategori.setSelectedItem("Ürünler");
        urunleriDoldur("Ürünler");

        cmbKategori.addActionListener(e -> {
            String secilen = (String) cmbKategori.getSelectedItem();
            urunleriDoldur(secilen);
        });

        btnEkle.addActionListener(e -> {
            Object secilen = cmbUrunler.getSelectedItem();
            if (secilen instanceof String) return;
            if (secilen instanceof Ürün) {
                Ürün u = (Ürün) secilen;
                sepet.add(u);
                listModel.addElement(u.toString());
                toplamGuncelle();
            }
        });
        btnSil.addActionListener(e -> {
            int seciliIndex = listSepet.getSelectedIndex();
            if (seciliIndex == -1) {
                JOptionPane.showMessageDialog(this, "Silmek için listeden bir ürün seç!");
                return;
            }

            sepet.remove(seciliIndex);
            listModel.remove(seciliIndex);
            toplamGuncelle();
        });
        btnSatinAl.addActionListener(e -> {
            if (sepet.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sepet boş!");
                return;
            }
            JOptionPane.showMessageDialog(this, "Satın alındı!");
        });

        setVisible(true);
    }
    private void urunleriDoldur(String kategori) {
        cmbUrunler.removeAllItems();
        if (kategori == null) return;
        if (kategori.equals("Ürünler")) {
            cmbUrunler.addItem("Ürün seçiniz...");

            cmbUrunler.addItem(new Tekstil("Tişört", 500, "Pamuk", "M", "Defacto"));
            cmbUrunler.addItem(new Tekstil("Pantolon", 900, "Kot", "L", "Mavi"));

            cmbUrunler.addItem(new CepTelefonu("Telefon", 20000, "Apple", "iPhone 15"));
            cmbUrunler.addItem(new CepTelefonu("Telefon", 15000, "Samsung", "S23"));

            cmbUrunler.addItem(new Ekmek("Ekmek", 10, "Somun", 200));
            cmbUrunler.addItem(new Ekmek("Ekmek", 12, "Kepekli", 250));

            toplamGuncelle();
            return;
        }
        else if (kategori.equals("Tekstil")) {
            cmbUrunler.addItem(new Tekstil("Tişört", 500, "Pamuk", "M", "Defacto"));
            cmbUrunler.addItem(new Tekstil("Pantolon", 900, "Kot", "L", "Mavi"));
        } else if (kategori.equals("Cep Telefonu")) {
            cmbUrunler.addItem(new CepTelefonu("Telefon", 20000, "Apple", "iPhone 15"));
            cmbUrunler.addItem(new CepTelefonu("Telefon", 15000, "Samsung", "S23"));
        } else if (kategori.equals("Ekmek")) {
            cmbUrunler.addItem(new Ekmek("Ekmek", 10, "Somun", 200));
            cmbUrunler.addItem(new Ekmek("Ekmek", 12, "Kepekli", 250));
        }
        toplamGuncelle();
    }
    private void toplamGuncelle() {
        double toplamFiyat = 0;
        double toplamKdv = 0;

        for (Ürün u : sepet) {
            toplamFiyat += u.getFiyat();
            toplamKdv += u.kdvUygula();
        }

        double genelToplam = toplamFiyat + toplamKdv;

        lblToplam.setText("<html>Ürünler: " + toplamFiyat + " TL<br>" +
                "Toplam KDV: " + toplamKdv + " TL<br>" +
                "<b>Genel Toplam: " + genelToplam + " TL</b></html>");
    }
}

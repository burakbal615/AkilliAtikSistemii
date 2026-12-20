package ui;

import exception.GecersizAgirlikException;
import exception.KapasiteAsimiException;
import model.*;
import storage.VeriYoneticisi;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AkilliAtikPaneli extends JFrame {
    // Modern Koyu Tema Renk Paleti
    private static final Color BG_ANA = new Color(18, 24, 38);         // #121826
    private static final Color BG_KART = new Color(30, 41, 59);        // #1E293B
    private static final Color BG_INPUT = new Color(15, 23, 42);       // #0F172A
    private static final Color VURGU_YESIL = new Color(16, 185, 129);  // #10B981
    private static final Color VURGU_MAVI = new Color(56, 189, 248);   // #38BDF8
    private static final Color VURGU_KIRMIZI = new Color(239, 68, 68); // #EF4444
    private static final Color YAZI_BEYAZ = new Color(248, 250, 252);  // #F8FAFC
    private static final Color YAZI_GRİ = new Color(148, 163, 184);    // #94A3B8
    private static final Color KENARLIK = new Color(51, 65, 85);       // #334155

    private List<Kullanici> kullanicilar;
    private List<Konteyner> konteynerler;

    // Üst Panel Göstergeleri
    private JLabel lblUstKarbon;
    private JLabel lblUstPuan;

    // Sekme 1 Bileşenleri
    private JComboBox<Kullanici> cmbKullanici;
    private JComboBox<Konteyner> cmbKonteyner;
    private JTextField txtAgirlik;
    private JTextArea txtSimulasyonLog;

    // Sekme 2 Bileşenleri
    private List<JProgressBar> dolulukBarlari = new ArrayList<>();
    private List<JLabel> durumEtiketleri = new ArrayList<>();

    // Sekme 3 Bileşenleri
    private DefaultTableModel gecmisTabloModeli;
    private DefaultTableModel liderlikTabloModeli;

    public AkilliAtikPaneli() {
        kullanicilar = VeriYoneticisi.varsayilanKullanicilariGetir();
        konteynerler = VeriYoneticisi.varsayilanKonteynerleriGetir();

        setTitle("EcoTrack IoT v2.0 | Akıllı Şehir Atık & Karbon Telemetri Merkezi");
        setSize(980, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_ANA);
        setLayout(new BorderLayout());

        // 1. Üst Modern Başlık ve Canlı İstatistik Barı
        add(ustHeaderOlustur(), BorderLayout.NORTH);

        // 2. Orta Sekmeli Kontrol Merkezi
        UIManager.put("TabbedPane.contentAreaColor", BG_ANA);
        UIManager.put("TabbedPane.selected", BG_KART);
        JTabbedPane sekmeler = new JTabbedPane();
        sekmeler.setFont(new Font("Segoe UI", Font.BOLD, 13));
        sekmeler.setBackground(BG_KART);
        sekmeler.setForeground(YAZI_BEYAZ);
        sekmeler.setBorder(new EmptyBorder(10, 15, 15, 15));

        sekmeler.addTab("  ⚡ IoT Sensör Terminali  ", atikSimulasyonSekmesiOlustur());
        sekmeler.addTab("  🗑️ Konteyner Doluluk Haritası  ", konteynerTakipSekmesiOlustur());
        sekmeler.addTab("  📊 Karbon Analitiği & Liderlik  ", raporSekmesiOlustur());

        add(sekmeler, BorderLayout.CENTER);
        arayuzuGuncelle();
    }

    private JPanel ustHeaderOlustur() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_KART);
        header.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, KENARLIK),
                new EmptyBorder(15, 22, 15, 22)
        ));

        // Sol Başlık
        JPanel solBaslik = new JPanel(new GridLayout(2, 1));
        solBaslik.setOpaque(false);
        JLabel lblAnaBaslik = new JLabel("ECOTRACK IoT KONTROL MERKEZİ");
        lblAnaBaslik.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblAnaBaslik.setForeground(VURGU_YESIL);

        JLabel lblAltBaslik = new JLabel("● IoT Sensör Ağı Aktif  |  Akıllı Atık Ayrıştırma & Karbon Ayak İzi Takibi");
        lblAltBaslik.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblAltBaslik.setForeground(YAZI_GRİ);
        solBaslik.add(lblAnaBaslik);
        solBaslik.add(lblAltBaslik);

        // Sağ KPI Kartları
        JPanel sagKartlar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        sagKartlar.setOpaque(false);

        lblUstKarbon = new JLabel("0.00 kg CO2");
        lblUstPuan = new JLabel("0 Yeşil Puan");

        sagKartlar.add(miniKpiKarti("KURTARILAN KARBON", lblUstKarbon, VURGU_YESIL));
        sagKartlar.add(miniKpiKarti("TOPLAM YEŞİL PUAN", lblUstPuan, VURGU_MAVI));

        header.add(solBaslik, BorderLayout.WEST);
        header.add(sagKartlar, BorderLayout.EAST);
        return header;
    }

    private JPanel miniKpiKarti(String baslik, JLabel degerEtiketi, Color vurguRengi) {
        JPanel kart = new JPanel(new GridLayout(2, 1));
        kart.setBackground(BG_INPUT);
        kart.setBorder(new CompoundBorder(
                new LineBorder(vurguRengi, 1, true),
                new EmptyBorder(6, 14, 6, 14)
        ));

        JLabel lblBaslik = new JLabel(baslik);
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblBaslik.setForeground(YAZI_GRİ);

        degerEtiketi.setFont(new Font("Segoe UI", Font.BOLD, 14));
        degerEtiketi.setForeground(vurguRengi);

        kart.add(lblBaslik);
        kart.add(degerEtiketi);
        return kart;
    }

    private JPanel atikSimulasyonSekmesiOlustur() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BG_ANA);
        panel.setBorder(new EmptyBorder(15, 10, 10, 10));

        // Sol/Üst Form Kartı
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 14));
        formPanel.setBackground(BG_KART);
        formPanel.setBorder(new CompoundBorder(
                new LineBorder(KENARLIK, 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));

        cmbKullanici = new JComboBox<>(kullanicilar.toArray(new Kullanici[0]));
        cmbKonteyner = new JComboBox<>(konteynerler.toArray(new Konteyner[0]));
        txtAgirlik = new JTextField();

        stilUygulaCombo(cmbKullanici);
        stilUygulaCombo(cmbKonteyner);
        txtAgirlik.setBackground(BG_INPUT);
        txtAgirlik.setForeground(YAZI_BEYAZ);
        txtAgirlik.setCaretColor(VURGU_YESIL);
        txtAgirlik.setFont(new Font("Segoe UI", Font.BOLD, 14));
        txtAgirlik.setBorder(new CompoundBorder(new LineBorder(KENARLIK, 1), new EmptyBorder(5, 8, 5, 8)));

        JButton btnAtikBirak = new JButton("SENSÖR TARTIMINI ONAYLA VE ATIĞI BIRAK");
        btnAtikBirak.setBackground(VURGU_YESIL);
        btnAtikBirak.setForeground(new Color(10, 20, 15));
        btnAtikBirak.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnAtikBirak.setFocusPainted(false);
        btnAtikBirak.setCursor(new Cursor(Cursor.HAND_CURSOR));

        formPanel.add(etiketOlustur("Vatandaş / Öğrenci Kimliği:"));
        formPanel.add(cmbKullanici);
        formPanel.add(etiketOlustur("Hedef Akıllı Konteyner (Otomatik Tür Algılama):"));
        formPanel.add(cmbKonteyner);
        formPanel.add(etiketOlustur("Dijital Kantar Ölçümü (kg):"));
        formPanel.add(txtAgirlik);
        formPanel.add(new JLabel(""));
        formPanel.add(btnAtikBirak);

        // Alt Canlı Telemetri Konsolu
        txtSimulasyonLog = new JTextArea();
        txtSimulasyonLog.setEditable(false);
        txtSimulasyonLog.setBackground(new Color(10, 15, 25));
        txtSimulasyonLog.setForeground(VURGU_YESIL);
        txtSimulasyonLog.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtSimulasyonLog.setBorder(new EmptyBorder(10, 12, 10, 12));
        txtSimulasyonLog.setText(">> [SİSTEM HAZIR] IoT konteyner sensörleri dinleniyor...\n");

        JScrollPane scrollLog = new JScrollPane(txtSimulasyonLog);
        scrollLog.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(KENARLIK, 1),
                " CANLI TELEMETRİ & İŞ KURALI GÜNLÜĞÜ ",
                0, 0, new Font("Segoe UI", Font.BOLD, 11), VURGU_MAVI
        ));
        scrollLog.setBackground(BG_KART);

        btnAtikBirak.addActionListener(e -> atikIsleminiGerceklestir());

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollLog, BorderLayout.CENTER);
        return panel;
    }

    private JPanel konteynerTakipSekmesiOlustur() {
        JPanel anaPanel = new JPanel(new GridLayout(konteynerler.size(), 1, 12, 12));
        anaPanel.setBackground(BG_ANA);
        anaPanel.setBorder(new EmptyBorder(15, 10, 10, 10));

        for (int i = 0; i < konteynerler.size(); i++) {
            Konteyner k = konteynerler.get(i);
            JPanel kart = new JPanel(new BorderLayout(15, 8));
            kart.setBackground(BG_KART);
            kart.setBorder(new CompoundBorder(
                    new LineBorder(KENARLIK, 1, true),
                    new EmptyBorder(12, 18, 12, 18)
            ));

            JLabel lblBaslik = new JLabel(k.getId() + "  •  " + k.getKonum() + "  [" + k.getAtikTuru().toUpperCase() + "]");
            lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lblBaslik.setForeground(YAZI_BEYAZ);

            JLabel lblDurum = new JLabel();
            lblDurum.setFont(new Font("Segoe UI", Font.BOLD, 12));
            durumEtiketleri.add(lblDurum);

            JPanel ustSatir = new JPanel(new BorderLayout());
            ustSatir.setOpaque(false);
            ustSatir.add(lblBaslik, BorderLayout.WEST);
            ustSatir.add(lblDurum, BorderLayout.EAST);

            JProgressBar bar = new JProgressBar(0, 100);
            bar.setStringPainted(true);
            bar.setFont(new Font("Segoe UI", Font.BOLD, 12));
            bar.setPreferredSize(new Dimension(400, 24));
            dolulukBarlari.add(bar);

            JButton btnBosalt = new JButton("Toplama Aracı Gönder");
            btnBosalt.setBackground(new Color(51, 65, 85));
            btnBosalt.setForeground(YAZI_BEYAZ);
            btnBosalt.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btnBosalt.setFocusPainted(false);
            btnBosalt.setCursor(new Cursor(Cursor.HAND_CURSOR));

            int index = i;
            btnBosalt.addActionListener(e -> {
                konteynerler.get(index).bosalt();
                arayuzuGuncelle();
                JOptionPane.showMessageDialog(this, k.getId() + " numaralı konteyner başarıyla boşaltıldı.");
            });

            kart.add(ustSatir, BorderLayout.NORTH);
            kart.add(bar, BorderLayout.CENTER);
            kart.add(btnBosalt, BorderLayout.EAST);
            anaPanel.add(kart);
        }

        return anaPanel;
    }

    private JPanel raporSekmesiOlustur() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 15, 15));
        panel.setBackground(BG_ANA);
        panel.setBorder(new EmptyBorder(15, 10, 10, 10));

        // Liderlik Tablosu
        liderlikTabloModeli = new DefaultTableModel(new String[]{"Öğrenci / Vatandaş No", "Ad Soyad", "Toplam Yeşil Puan", "Karbon Tasarrufu (kg CO2)"}, 0);
        JTable tblLiderlik = new JTable(liderlikTabloModeli);
        tabloStilUygula(tblLiderlik);
        JScrollPane scrollLider = new JScrollPane(tblLiderlik);
        scrollLider.getViewport().setBackground(BG_KART);
        scrollLider.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(KENARLIK, 1), " YEŞİL PUAN LİDERLİK TABLOSU ",
                0, 0, new Font("Segoe UI", Font.BOLD, 12), VURGU_YESIL
        ));

        // İşlem Geçmişi Tablosu
        gecmisTabloModeli = new DefaultTableModel(new String[]{"Tarih", "Kullanıcı", "Konteyner", "Atık Türü", "Ağırlık (kg)", "Kazanılan Puan", "CO2 Tasarrufu"}, 0);
        JTable tblGecmis = new JTable(gecmisTabloModeli);
        tabloStilUygula(tblGecmis);
        JScrollPane scrollGecmis = new JScrollPane(tblGecmis);
        scrollGecmis.getViewport().setBackground(BG_KART);
        scrollGecmis.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(KENARLIK, 1), " TÜM IoT ATIK AYRIŞTIRMA LOGLARI ",
                0, 0, new Font("Segoe UI", Font.BOLD, 12), VURGU_MAVI
        ));

        panel.add(scrollLider);
        panel.add(scrollGecmis);
        return panel;
    }

    private JLabel etiketOlustur(String metin) {
        JLabel lbl = new JLabel(metin);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(YAZI_BEYAZ);
        return lbl;
    }

    private void stilUygulaCombo(JComboBox<?> combo) {
        combo.setBackground(BG_INPUT);
        combo.setForeground(YAZI_BEYAZ);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    }

    private void tabloStilUygula(JTable tablo) {
        tablo.setBackground(BG_KART);
        tablo.setForeground(YAZI_BEYAZ);
        tablo.setGridColor(KENARLIK);
        tablo.setRowHeight(26);
        tablo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JTableHeader header = tablo.getTableHeader();
        header.setBackground(BG_INPUT);
        header.setForeground(VURGU_MAVI);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
    }

    private void atikIsleminiGerceklestir() {
        try {
            String girilenMetin = txtAgirlik.getText().trim().replace(",", ".");
            if (girilenMetin.isEmpty()) {
                throw new GecersizAgirlikException("Lütfen sensör ağırlık değerini boş bırakmayın!");
            }

            double agirlik = Double.parseDouble(girilenMetin);
            if (agirlik <= 0 || agirlik > 50) {
                throw new GecersizAgirlikException("Ağırlık 0 kg'dan büyük ve tek seferde en fazla 50 kg olmalıdır!");
            }

            Kullanici seciliKullanici = (Kullanici) cmbKullanici.getSelectedItem();
            Konteyner seciliKonteyner = (Konteyner) cmbKonteyner.getSelectedItem();

            seciliKonteyner.atikEkle(agirlik);

            Atik islenenAtik;
            switch (seciliKonteyner.getAtikTuru()) {
                case "Plastik": islenenAtik = new PlastikAtik(agirlik); break;
                case "Cam": islenenAtik = new CamAtik(agirlik); break;
                case "Metal": islenenAtik = new MetalAtik(agirlik); break;
                default: islenenAtik = new ElektronikAtik(agirlik); break;
            }

            double kazanilanPuan = islenenAtik.yesilPuanHesapla();
            double kurtarilanKarbon = islenenAtik.karbonTasarrufuHesapla();

            seciliKullanici.kazanimEkle(kazanilanPuan, kurtarilanKarbon);

            VeriYoneticisi.islemKaydet(
                    islenenAtik.getTarih(), seciliKullanici.getAdSoyad(),
                    seciliKonteyner.getId(), islenenAtik.getTur(),
                    agirlik, kazanilanPuan, kurtarilanKarbon
            );

            txtSimulasyonLog.append(String.format(
                    ">> [%s] %s -> %s (%s): %.2f kg | +%.1f Puan | %.2f kg CO2 tasarrufu.\n",
                    islenenAtik.getTarih(), seciliKullanici.getAdSoyad(),
                    seciliKonteyner.getId(), islenenAtik.getTur(), agirlik, kazanilanPuan, kurtarilanKarbon
            ));

            if (seciliKonteyner.kritikSeviyedeMi()) {
                txtSimulasyonLog.append("   [ALARM] " + seciliKonteyner.getId() + " doluluk oranı %85'i aştı! Belediye rotasına eklendi.\n");
            }

            txtAgirlik.setText("");
            arayuzuGuncelle();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Hatalı veri formatı! Lütfen sadece sayısal ağırlık giriniz.", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
        } catch (GecersizAgirlikException | KapasiteAsimiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "İş Kuralı Uyarısı", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void arayuzuGuncelle() {
        for (int i = 0; i < konteynerler.size(); i++) {
            Konteyner k = konteynerler.get(i);
            int yuzde = k.getDolulukYuzdesi();
            JProgressBar bar = dolulukBarlari.get(i);
            bar.setValue(yuzde);
            bar.setString(String.format("%% %d Dolu  (%.1f / %.1f kg)", yuzde, k.getMevcutDolulukKg(), k.getKapasiteKg()));

            if (k.kritikSeviyedeMi()) {
                bar.setForeground(VURGU_KIRMIZI);
                durumEtiketleri.get(i).setText("● KRİTİK DOLULUK - Araç Bekleniyor");
                durumEtiketleri.get(i).setForeground(VURGU_KIRMIZI);
            } else {
                bar.setForeground(VURGU_YESIL);
                durumEtiketleri.get(i).setText("● AKTİF İZLEME - Normal");
                durumEtiketleri.get(i).setForeground(VURGU_YESIL);
            }
        }

        liderlikTabloModeli.setRowCount(0);
        double genelKarbon = 0;
        double genelPuan = 0;
        for (Kullanici u : kullanicilar) {
            liderlikTabloModeli.addRow(new Object[]{
                    u.getKullaniciNo(), u.getAdSoyad(),
                    String.format("%.1f Puan", u.getToplamYesilPuan()),
                    String.format("%.2f kg", u.getToplamKarbonTasarrufu())
            });
            genelKarbon += u.getToplamKarbonTasarrufu();
            genelPuan += u.getToplamYesilPuan();
        }

        lblUstKarbon.setText(String.format("%.2f kg CO2", genelKarbon));
        lblUstPuan.setText(String.format("%.0f Puan", genelPuan));

        gecmisTabloModeli.setRowCount(0);
        for (String[] satir : VeriYoneticisi.gecmisKayitlariOku()) {
            gecmisTabloModeli.addRow(satir);
        }
    }
}
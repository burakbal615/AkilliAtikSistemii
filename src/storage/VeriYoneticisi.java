package storage;

import model.Konteyner;
import model.Kullanici;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VeriYoneticisi {
    private static final String LOG_DOSYASI = "atik_gecmisi.csv";

    public static List<Kullanici> varsayilanKullanicilariGetir() {
        List<Kullanici> liste = new ArrayList<>();
        liste.add(new Kullanici("202601", "Tunahan Çoban", 120.0, 14.5));
        liste.add(new Kullanici("202602", "Arda Sağlamlı", 210.0, 26.0));
        liste.add(new Kullanici("202603", "Burak Bal", 85.0, 9.2));
        return liste;
    }

    public static List<Konteyner> varsayilanKonteynerleriGetir() {
        List<Konteyner> liste = new ArrayList<>();
        liste.add(new Konteyner("KNT-01", "", "Plastik", 1000.0, 38.0));
        liste.add(new Konteyner("KNT-02", "", "Cam", 1000.0, 12.0));
        liste.add(new Konteyner("KNT-03", "", "Metal", 1000.0, 52.0));
        liste.add(new Konteyner("KNT-04", "", "Elektronik", 1000.0, 8.5));
        return liste;
    }

    public static void islemKaydet(String tarih, String kullanici, String konteyner, String tur, double agirlik, double puan, double karbon) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_DOSYASI, true))) {
            String satir = String.format("%s;%s;%s;%s;%.2f;%.1f;%.2f", tarih, kullanici, konteyner, tur, agirlik, puan, karbon);
            writer.write(satir);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Log dosyasına yazma hatası: " + e.getMessage());
        }
    }

    public static List<String[]> gecmisKayitlariOku() {
        List<String[]> kayitlar = new ArrayList<>();
        File dosya = new File(LOG_DOSYASI);
        if (!dosya.exists()) return kayitlar;

        try (BufferedReader reader = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = reader.readLine()) != null) {
                kayitlar.add(satir.split(";"));
            }
        } catch (IOException e) {
            System.err.println("Log okuma hatası: " + e.getMessage());
        }
        return kayitlar;
    }
}
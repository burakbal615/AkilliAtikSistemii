package model;

public class Kullanici {
    private String kullaniciNo;
    private String adSoyad;
    private double toplamYesilPuan;
    private double toplamKarbonTasarrufu;

    public Kullanici(String kullaniciNo, String adSoyad, double toplamYesilPuan, double toplamKarbonTasarrufu) {
        this.kullaniciNo = kullaniciNo;
        this.adSoyad = adSoyad;
        this.toplamYesilPuan = toplamYesilPuan;
        this.toplamKarbonTasarrufu = toplamKarbonTasarrufu;
    }

    public void kazanimEkle(double puan, double karbon) {
        this.toplamYesilPuan += puan;
        this.toplamKarbonTasarrufu += karbon;
    }

    public String getKullaniciNo() { return kullaniciNo; }
    public String getAdSoyad() { return adSoyad; }
    public double getToplamYesilPuan() { return toplamYesilPuan; }
    public double getToplamKarbonTasarrufu() { return toplamKarbonTasarrufu; }

    @Override
    public String toString() {
        return kullaniciNo + " - " + adSoyad;
    }
}
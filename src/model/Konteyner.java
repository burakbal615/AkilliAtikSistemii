package model;

import exception.KapasiteAsimiException;

public class Konteyner {
    private String id;
    private String konum;
    private String atikTuru;
    private double kapasiteKg;
    private double mevcutDolulukKg;

    public Konteyner(String id, String konum, String atikTuru, double kapasiteKg, double mevcutDolulukKg) {
        this.id = id;
        this.konum = konum;
        this.atikTuru = atikTuru;
        this.kapasiteKg = kapasiteKg;
        this.mevcutDolulukKg = mevcutDolulukKg;
    }

    public void atikEkle(double agirlik) throws KapasiteAsimiException {
        if (mevcutDolulukKg + agirlik > kapasiteKg) {
            double kalan = kapasiteKg - mevcutDolulukKg;
            throw new KapasiteAsimiException(
                    String.format("Konteyner kapasitesi yetersiz! En fazla %.2f kg atık ekleyebilirsiniz.", kalan)
            );
        }
        this.mevcutDolulukKg += agirlik;
    }

    public void bosalt() {
        this.mevcutDolulukKg = 0.0;
    }

    public int getDolulukYuzdesi() {
        return (int) Math.round((mevcutDolulukKg / kapasiteKg) * 100.0);
    }

    public boolean kritikSeviyedeMi() {
        return getDolulukYuzdesi() >= 85;
    }

    public String getId() { return id; }
    public String getKonum() { return konum; }
    public String getAtikTuru() { return atikTuru; }
    public double getKapasiteKg() { return kapasiteKg; }
    public double getMevcutDolulukKg() { return mevcutDolulukKg; }

    @Override
    public String toString() {
        return id + " - " + konum + " (" + atikTuru + ")";
    }
}
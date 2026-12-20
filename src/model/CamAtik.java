package model;

public class CamAtik extends Atik {
    public CamAtik(double agirlikKg) {
        super("Cam", agirlikKg);
    }

    @Override
    public double yesilPuanHesapla() {
        return getAgirlikKg() * 10.0;
    }

    @Override
    public double karbonTasarrufuHesapla() {
        return getAgirlikKg() * 0.9;
    }
}
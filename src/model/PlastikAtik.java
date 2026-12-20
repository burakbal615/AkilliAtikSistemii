package model;

public class PlastikAtik extends Atik {
    public PlastikAtik(double agirlikKg) {
        super("Plastik", agirlikKg);
    }

    @Override
    public double yesilPuanHesapla() {
        return getAgirlikKg() * 15.0;
    }

    @Override
    public double karbonTasarrufuHesapla() {
        return getAgirlikKg() * 1.8;
    }
}
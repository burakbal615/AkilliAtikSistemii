package model;

public class ElektronikAtik extends Atik {
    public ElektronikAtik(double agirlikKg) {
        super("Elektronik", agirlikKg);
    }

    @Override
    public double yesilPuanHesapla() {
        return getAgirlikKg() * 50.0;
    }

    @Override
    public double karbonTasarrufuHesapla() {
        return getAgirlikKg() * 8.5;
    }
}
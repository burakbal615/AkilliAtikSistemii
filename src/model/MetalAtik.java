package model;

public class MetalAtik extends Atik {
    public MetalAtik(double agirlikKg) {
        super("Metal", agirlikKg);
    }

    @Override
    public double yesilPuanHesapla() {
        return getAgirlikKg() * 25.0;
    }

    @Override
    public double karbonTasarrufuHesapla() {
        return getAgirlikKg() * 4.2;
    }
}
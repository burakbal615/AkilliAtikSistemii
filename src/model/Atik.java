package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Atik {
    private String tur;
    private double agirlikKg;
    private String tarih;

    public Atik(String tur, double agirlikKg) {
        this.tur = tur;
        this.agirlikKg = agirlikKg;
        this.tarih = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }

    public abstract double yesilPuanHesapla();
    public abstract double karbonTasarrufuHesapla();

    public String getTur() { return tur; }
    public double getAgirlikKg() { return agirlikKg; }
    public String getTarih() { return tarih; }
}
package com.inceli.a18122025vt;

public class Urun {
    private String kod;
    private String ad;
    private int miktar;
    private double fiyat;

    @Override
    public String toString() {
        return ad +"|"+ fiyat;
    }

    public Urun(String kod, String ad, int miktar, double fiyat) {
        this.kod = kod;
        this.ad = ad;
        this.miktar = miktar;
        this.fiyat = fiyat;
    }

    public String getKod() {
        return kod;
    }

    public void setKod(String kod) {
        this.kod = kod;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }
}

package edu_transport;

public class Mobil extends Kendaraan {

    public Mobil(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif 80% (0.8)
        double kecepatanEfektif = this.kecepatanMaks * 0.8;
        return jarak / kecepatanEfektif;
    }
}

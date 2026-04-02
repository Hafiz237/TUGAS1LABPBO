package edu_transport;

public class Motor extends Kendaraan {

    public Motor(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif 90% (0.9)
        double kecepatanEfektif = this.kecepatanMaks * 0.9;
        return jarak / kecepatanEfektif;
    }
}

package edu_transport;

public class MainApp {
    public static void main(String[] args) {
        double jarakTempuh = 120.0;

        Kendaraan mobilSaya = new Mobil("Toyota Avanza", 150);
        Kendaraan motorSaya = new Motor("Honda Vario", 110);

        System.out.println("=== PERHITUNGAN WAKTU TEMPUH (" + jarakTempuh + " KM) ===");

        double waktuMobil = mobilSaya.hitungWaktuTempuh(jarakTempuh);
        System.out.printf("Mobil: %s\n", mobilSaya.getNama());
        System.out.printf("Estimasi Waktu: %.2f Jam\n\n", waktuMobil);

        double waktuMotor = motorSaya.hitungWaktuTempuh(jarakTempuh);
        System.out.printf("Motor: %s\n", motorSaya.getNama());
        System.out.printf("Estimasi Waktu: %.2f Jam\n", waktuMotor);
    }
}

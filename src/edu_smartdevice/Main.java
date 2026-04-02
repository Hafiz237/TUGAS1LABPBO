package edu_smartdevice;

public class Main {
    public static void main(String[] args) {
        SmartWatch watch = new SmartWatch();

        System.out.println("Status Awal Baterai: " + watch.getBatteryLevel() + "%");

        watch.chargeBattery(45);
        watch.chargeBattery(70);

        watch.connectWifi("Rumah_Digital");

        System.out.println("\n--- RINGKASAN STATUS PERANGKAT ---");
        System.out.println("Level Baterai : " + watch.getBatteryLevel() + "%");
        System.out.println("Terhubung WiFi: " + (watch.isConnected() ? "Ya (" + watch.getSsid() + ")" : "Tidak"));
    }
}

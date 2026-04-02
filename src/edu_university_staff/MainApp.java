package edu_university_staff;

public class MainApp {
    public static void main(String[] args) {
        Pegawai[] daftarPegawai = new Pegawai[4];

        daftarPegawai[0] = new Dosen("pak Aris", 5000000, 12);
        daftarPegawai[1] = new Dosen("bu Siska", 5000000, 10);
        daftarPegawai[2] = new StaffAdministrasi("Budi", 3000000, 5);
        daftarPegawai[3] = new StaffAdministrasi("Ani", 3000000, 8);

        // Menampilkan data
        System.out.println("DAFTAR GAJI PEGAWAI UNIVERSITAS");
        System.out.println("---------------------------------------");
        System.out.printf("%-15s | %-15s\n", "Nama Pegawai", "Total Gaji");
        System.out.println("---------------------------------------");

        for (Pegawai p : daftarPegawai) {
            System.out.printf("%-15s | Rp %,.0f\n", p.getNama(), p.hitungGaji());
        }
        System.out.println("---------------------------------------");
    }
}

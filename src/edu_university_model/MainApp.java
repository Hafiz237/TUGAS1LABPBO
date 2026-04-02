package edu_university_model;

public class MainApp {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("220101", "Andi Wijaya", 3.85);
        Mahasiswa mhs2 = new Mahasiswa("220102", "Budi Santoso", 3.25);
        Mahasiswa mhs3 = new Mahasiswa("220103", "Citra Lestari", 2.40);

        Mahasiswa[] daftarMahasiswa = {mhs1, mhs2, mhs3};

        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-10s | %-20s | %-5s | %-15s\n", "NIM", "NAMA", "IPK", "KATEGORI");
        System.out.println("---------------------------------------------------------------");

        for (Mahasiswa m : daftarMahasiswa) {
            System.out.printf("%-10s | %-20s | %-5.2f | %-15s\n",
                    m.getNim(), m.getNama(), m.getIpk(), m.getKategoriIPK());
        }
    }
}

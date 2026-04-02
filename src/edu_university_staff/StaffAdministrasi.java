package edu_university_staff;

public class StaffAdministrasi extends Pegawai {
    private int jamLembur;

    public StaffAdministrasi(String nama, double gajiPokok, int jamLembur) {
        super(nama, gajiPokok);
        this.jamLembur = jamLembur;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (jamLembur * 50000);
    }
}

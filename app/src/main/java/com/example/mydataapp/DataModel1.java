package com.example.mydataapp;

public class DataModel1 {
    private String nim;
    private final String nama;
    private String prodi;
    private String kelas;
    private String alamat;
    private String email;

    public DataModel1(String nim, String nama, String prodi,
                      String kelas, String alamat, String email) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.kelas = kelas;
        this.alamat = alamat;
        this.email = email;
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getProdi() { return prodi; }
    public String getKelas() { return kelas; }
    public String getAlamat() { return alamat; }
    public String getEmail() { return email; }
}
package com.example.keretaticketapp;

public class Tiket {
    private String id, nama, rute, jadwal, harga;

    public Tiket(String id, String nama, String rute, String jadwal, String harga) {
        this.id = id;
        this.nama = nama;
        this.rute = rute;
        this.jadwal = jadwal;
        this.harga = harga;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getRute() { return rute; }
    public String getJadwal() { return jadwal; }
    public String getHarga() { return harga; }
}


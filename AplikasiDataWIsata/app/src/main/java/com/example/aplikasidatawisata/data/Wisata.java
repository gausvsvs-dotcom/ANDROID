package com.example.aplikasidatawisata.data;

public class Wisata {

    private int id;
    private String nama_tempat;
    private String kota;
    private int harga_tiket;
    private String jam_operasional;
    private String deskripsi;

    public Wisata() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama_tempat() {
        return nama_tempat;
    }

    public void setNama_tempat(String nama_tempat) {
        this.nama_tempat = nama_tempat;
    }

    public String getKota() {
        return kota;
    }

    public void setKota(String kota) {
        this.kota = kota;
    }

    public int getHarga_tiket() {
        return harga_tiket;
    }

    public void setHarga_tiket(int harga_tiket) {
        this.harga_tiket = harga_tiket;
    }

    public String getJam_operasional() {
        return jam_operasional;
    }

    public void setJam_operasional(String jam_operasional) {
        this.jam_operasional = jam_operasional;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
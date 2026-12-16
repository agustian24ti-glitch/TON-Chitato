package com.example.ton_chitato.room;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_snacks")
public class FavoriteSnack {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String namaProduk;
    public String varianRasa;
    public int harga;
    public int jumlah;

    public FavoriteSnack(String namaProduk, String varianRasa, int harga, int jumlah) {
        this.namaProduk = namaProduk;
        this.varianRasa = varianRasa;
        this.harga = harga;
        this.jumlah = jumlah;
    }
}
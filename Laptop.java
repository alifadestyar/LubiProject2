/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lubiproject1;
import java.util.Scanner;
/**
 *
 * @author Lintang
 */
public class Laptop {
    public String merk;
    public int harga;
    public String warna;

    public Laptop(String merk, int harga, String warna) {
        this.merk  = merk;
        this.harga = harga;
        this.warna = warna;
    }

    public void tampilSpek() {
        System.out.println("=== SPESIFIKASI LAPTOP ===");
        System.out.println("Merk  : " + merk);
        System.out.println("Warna : " + warna);
        System.out.println("Harga : Rp " + harga);
        System.out.println("==========================");
    }

    public int diskon(int persen) {
        return harga - (harga * persen / 100);
    }
}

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
public class PerpustakaanMini {
    static String[] daftarBuku = {
        "Laut Bercerita",
        "Bumi Manusia",
        "Janji",
        "Perahu Kertas",
        "Hujan"
    };

    // Method 1: tampilDaftarBuku() — void, tanpa return
    static void tampilDaftarBuku() {
        System.out.println("=== DAFTAR BUKU TERSEDIA ===");
        for (int i = 0; i < daftarBuku.length; i++) {
            System.out.println((i + 1) + ". " + daftarBuku[i]);
        }
        System.out.println("============================");
    }

    // Method 2: cariBuku(String judul) — return boolean
    static boolean cariBuku(String judul) {
        for (String buku : daftarBuku) {
            if (buku.equalsIgnoreCase(judul)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Panggil method tampilDaftarBuku()
        tampilDaftarBuku();

        // Minta input judul dari user
        System.out.print("Masukkan judul buku yang dicari: ");
        String inputJudul = scan.nextLine();

        // Panggil method cariBuku() dan cek hasilnya
        boolean ketemu = cariBuku(inputJudul);

        if (ketemu) {
            System.out.println("✓ Buku tersedia!");
        } else {
            System.out.println("✗ Buku tidak ditemukan.");
        }

        scan.close();
    }
}
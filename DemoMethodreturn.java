/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lubiproject1;

/**
 *
 * @author Lintang
 */
public class DemoMethodreturn {
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    static boolean isGenap(int angka) {
        return (angka % 2 == 0);
    }

    public static void main(String[] args) {
        int luas = hitungLuas(10, 5);
        System.out.println("Luas Persegi Panjang: " + luas);
        System.out.println("Luas Lain: " + hitungLuas(7, 3));

        int nilai = 10;
        if (isGenap(nilai)) {
            System.out.println(nilai + " adalah Genap");
        } else {
            System.out.println(nilai + " adalah Ganjil");
        }
    }
}

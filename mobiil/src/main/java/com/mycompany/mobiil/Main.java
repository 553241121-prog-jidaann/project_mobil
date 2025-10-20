/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mobiil;

public class Main {
    public static void main(String[] args) {
        
        // Buat objek pertama
        Mobiil mobil1 = new Mobiil();
        mobil1.setMerk("Toyota");
        mobil1.setModel("Innova Venturer");
        mobil1.setTahunPembuatan(2020);
        
        // Buat objek kedua
        Mobiil mobil2 = new Mobiil();
        mobil2.setMerk("Honda");
        mobil2.setModel("HRV");
        mobil2.setTahunPembuatan(2024);
        
        // Tampilkan informasi kedua mobil
        System.out.println("\n--- Informasi Mobil 1 ---");
        mobil1.infoMobil();
        
        System.out.println("\n--- Informasi Mobil 2 ---");
        mobil2.infoMobil();
    }
}
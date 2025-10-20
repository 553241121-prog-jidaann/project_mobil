/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mobiil;

public class Mobiil {
    // Atribut private
    private String merk;
    private String model;
    private int tahunPembuatan;
    
    // Constructor default
    public Mobiil() {
    }
    
    // Constructor dengan parameter
    public Mobiil(String merk, String model, int tahunPembuatan) {
        this.merk = merk;
        this.model = model;
        this.tahunPembuatan = tahunPembuatan;
    }
    
    // Getter dan Setter untuk merk
    public String getMerk() {
        return merk;
    }
    
    public void setMerk(String merk) {
        this.merk = merk;
    }
    
    // Getter dan Setter untuk model
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    // Getter dan Setter untuk tahunPembuatan
    public int getTahunPembuatan() {
        return tahunPembuatan;
    }
    
    public void setTahunPembuatan(int tahunPembuatan) {
        this.tahunPembuatan = tahunPembuatan;
    }
    
    // Method untuk menampilkan informasi mobil
    public void infoMobil() {
        System.out.println("Merk           : " + merk);
        System.out.println("Model          : " + model);
        System.out.println("Tahun Pembuatan: " + tahunPembuatan);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.utspraktikum;

/**
 *
 * @author LENOVO
 */
public class MainUTS {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil("B 1234 CD", "Toyota", 2020, 4, "Bensin");
        Motor motor1 = new Motor("D 5678 EF", "Yamaha", 2022, true);

        System.out.println("______Data Mobil______");
        mobil1.tampilkanInfo();

        System.out.println("\n______Data Motor______");
        motor1.tampilkanInfo();
    }
}


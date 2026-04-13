/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TesDanTugas;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author USER MSI
 */
public class TugasArrayList {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> daftarBuah = new ArrayList<>();

        String pilihan;

        do {
            System.out.print("Masukkan nama buah : ");
            String namaBuah = input.nextLine();
            daftarBuah.add(namaBuah);

            System.out.print("Apakah anda ingin menambah data (y/n)? ");
            pilihan = input.nextLine();
        } while (pilihan.equalsIgnoreCase("y"));

        System.out.println("\n--- Daftar Nama Buah ---: ");
        for (int i = 0; i < daftarBuah.size(); i++) {
            System.out.println("Nama buah " + (i + 1) + " : " + daftarBuah.get(i));
        }

        input.close();
    }
}

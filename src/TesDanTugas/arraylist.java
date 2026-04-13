/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TesDanTugas;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author USER MSI
 */
public class arraylist {

    public static void main(String[] args) {
        //array konvesional
        String[] nama = new String[5];
        nama[0] = "udin";
        //nama.length

        //arraylist
        ArrayList<String> nama_mhs = new ArrayList<String>();
        nama_mhs.add("udin"); //indeks 0
        nama_mhs.add("budi"); //indeks 1
        System.out.println("for each");
        for (String nm : nama_mhs) {
            System.out.println(nm);
        }
        nama_mhs.add(1, "sari");
        
        System.out.println("for each setelah add indeks ke 1");
        for (String nm:nama_mhs) {
            System.out.println(nm);
        }
         nama_mhs.clear();
        System.out.println("data setelah clear");
        for(String nm:nama_mhs){
            System.out.println(nm);
        }
    }
}

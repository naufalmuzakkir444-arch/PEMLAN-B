/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TesDanTugas;

import java.util.Scanner;

/**
 *
 * @author USER MSI
 */
public class array01 {

    public static void main(String[] args) {
        //[] nilai = {1, 2, 3};
        //function = length
        //System.out.println(nilai[2]);
        
        // change data
        //nilai [2]=10;
        
        //System.out.println(nilai[2]);
        System.out.println("jumlah nilai = ");
        Scanner scan = new Scanner(System.in);
        int jumlah = scan.nextInt();
        double[] values = new double[jumlah];
       for (int i=0; i<values.length;i++) {
           System.out.println("input values indeks ke-"+i);
           values[i]=scan.nextDouble();
       }
       System.out.println(" Nilai array");
        for (double indeks:values) {
            System.out.println("values = "+indeks);
        }
    }
}

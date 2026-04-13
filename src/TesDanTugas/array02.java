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
public class array02 {

    public static void main(String[] args) {
        int[] data = {7,3,2,5,1};
        //rerata
        double jumlah_indeks = data.length;
        double sum = 0;
        for (int i=0;i<jumlah_indeks;i++){
            sum = sum + data[i];
        }
        double rerata = sum/jumlah_indeks;
        System.out.println("retata = "+rerata);
        
        //nilai tertinggi
        double nilai_tertinggi = 0;
        double nilai_terendah = 100;
        for (int i=0;i<jumlah_indeks;i++){
            if (data[i]>nilai_tertinggi)
                nilai_tertinggi = data[i];
            
            if (data[i]<nilai_terendah)
                nilai_terendah=data[i];
        }
        
        System.out.println("nilai tertinggi = "+nilai_tertinggi);
        System.out.println("nilai terendah = "+nilai_terendah);
        
        System.out.println("indeks tengah = "+jumlah_indeks / 2);
        
        String[] nim = new String[5];
        String[] nama = new String[5]; 
        double[] nilai = new double[5];
        
        Scanner input = new Scanner(System.in);
        for (int i=0;i<nim.length;i++){
            System.out.print("nim = ");
            nim[i] = input.next();
            System.out.print("nama = ");
            nama[i] = input.next();
            System.out.print("nilai = ");
            nilai[i] = input.nextDouble();
        }
        
        int[][] array2d = new int[2][2];
        System.out.println(array2d.length);
          System.out.println(array2d[0].length);
          for (int i=0;i<array2d.length;i++){
              for (int j=0;j<array2d[i].length;j++){
                  System.out.println("input data = ");array2d[i][j]=input.nextInt();
            }
        }
        
         for (int i=0; i < array2d.length; i++) {       
             for (int j=0; j < array2d[i].length; j++) {
                  System.out.print(array2d[i][j]);
                   System.out.print(" ");
             }
              System.out.println("");
         }
    }
}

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
public class ArrayList2 {

    public static void main(String[] args) {
        ArrayList<dataMahasiswa> mhs = new ArrayList<dataMahasiswa>();
        dataMahasiswa dm = new dataMahasiswa("udin", 3.00);
        mhs.add(dm);
        dataMahasiswa dm_1 = new dataMahasiswa("budi", 3.50);
        mhs.add(dm_1);
       
        for(dataMahasiswa d:mhs) {
            System.out.println(d.getNama());
            System.out.print(" ");
            System.out.print(d.getIpk());
            System.out.println(" ");
        }
        
    }
}


class dataMahasiswa {

    String nama;
    double ipk;

    public dataMahasiswa(String nama, double ipk) {
        this.nama = nama;
        this.ipk = ipk;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }
    
    public String getNama() {
        return nama;
    }

    public double getIpk() {
        return ipk;
    }
    
    
    
}

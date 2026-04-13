
package TesDanTugas;


public class BelajarArrayNilaiRataRata {
    public static void main(String[] args) {
        int [] array = {7, 3, 2, 5, 1};
        
        double total = 0;
        for (int i = 0; i < array.length; i++) {
            total += array[i];      
        }
        
        double rataRata = (double) total / array.length;
        
        System.out.println("Data Array: [7, 3, 2, 5, 1]");
        System.out.println("Total Nilai: " + (int)total);
        System.out.println("Jumlah Elemen: " + array.length);
        System.out.println("Nilai rata-rata: " + rataRata);
    }
}

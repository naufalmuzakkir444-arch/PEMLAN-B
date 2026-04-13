
package TesDanTugas;
import java.util.Arrays;

public class BelajarArrayNilaiTengah {
  public static void main(String[] args) {
      int[] angka = {7, 3, 2, 5, 1};
      
      Arrays.sort(angka);
      
      double median;
      int n = angka.length;
      
      if (n % 2 == 0) {
          
          median = ((double)angka[n/2] + (double)angka[n/2 - 1]) / 2;
          } else {
          
          median = (double) angka[n/2];
      }
      
      System.out.println("Array setelah diurutkan: " + Arrays.toString(angka));
      System.out.println("Nilai Tengah (Median): " + median);
  } 
}

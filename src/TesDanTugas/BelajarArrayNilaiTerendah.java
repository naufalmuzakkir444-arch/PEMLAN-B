
package TesDanTugas;


public class BelajarArrayNilaiTerendah {

    public static void main(String[] args) {
        int[] array = {7, 3, 2, 5, 1};

        int min = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        
        System.out.println("Data Array: [7, 3, 2, 5, 1]");
        System.out.println("Nilai terendah: " + min);
    }
}

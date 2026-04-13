package TesDanTugas;

public class BelajarArrayNilaiTertinggi {

    public static void main(String[] args) {
        int[] data = {7, 3, 2, 5, 1,};

        int max = data[0];

        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
            }
        }

        System.out.println("Data Array: [7, 3, 2, 5, 1]");
        System.out.println("Nilai tertinggi: " + max);
    }
}

package TesDanTugas;

import java.util.Arrays;
import java.util.Scanner;

public class TugasBinarySearch {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int data[] = {2, 5, 1, 1, 0, 1, 6, 3, 1, 0, 0, 2, 0};

        Arrays.sort(data);

        System.out.println("Data setelah diurutkan:");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }

        System.out.println("\n\nMasukkan angka yang dicari: ");
        int search = input.nextInt();

        int low = 0;
        int high = data.length - 1;
        boolean ditemukan = false;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (data[mid] == search) {
                System.out.println("Angka ditemukan pada indeks ke-" + mid);
                ditemukan = true;
                break;
            } else if (data[mid] < search) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (!ditemukan) {
            System.out.println("Angka tidak dapat ditemukan");
        }
    }
}

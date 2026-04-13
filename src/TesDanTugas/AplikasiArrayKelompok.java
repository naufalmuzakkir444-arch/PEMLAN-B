
package TesDanTugas;

import java.util.Scanner;


public class AplikasiArrayKelompok {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] nama = new String[5];
        double[] nilai = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Nama mahasiswa ke-" + (i + 1) + ": ");
            nama[i] = input.nextLine();

            System.out.print("Nilai tugas: ");
            nilai[i] = input.nextDouble();
            input.nextLine();
        }

        System.out.println("\n--- Data Nilai Kelompok ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(nama[i] + " : " + nilai[i]);
        }

        double total = 0;
        for (int i = 0; i < 5; i++) {
            total = total + nilai[i];
        }

        double rata = total / 5;

        System.out.println("\nRata-rata nilai: " + rata);
    }
}

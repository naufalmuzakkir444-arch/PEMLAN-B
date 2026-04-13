package TesDanTugas;

public class TugasLinearSearch {

    public static void main(String[] args) {

        int[] indeks = {2, 6, 1, 7, 8};
        int search = 7;

        boolean ditemukan = false;

        for (int i = 0; i < indeks.length; i++) {

            if (search == indeks[i]) {
                System.out.println("Angka " + search + " ditemukan pada posisi ke-" + i);
                ditemukan = true;
                return;
            }
        }
        if (!ditemukan) {
            System.out.println("Angka " + search + " tidak ada dalam indeks.");
        }

    }
}

package pemogramanlanjut;

import java.util.Scanner;

public class Tugas1TemaSosialBudayaKalimantan {

    static Scanner sc = new Scanner(System.in);
    static String username, password;
    static boolean isLogin = false;

    public static void registrasi() {
        System.out.print("Masukkan username: ");
        username = sc.nextLine();
        System.out.print("Masukkan password: ");
        password = sc.nextLine();
        System.out.println("Registrasi berhasil!\n");
    }

    public static void login() {
        System.out.print("Masukkan username: ");
        String u = sc.nextLine();
        System.out.print("Masukkan password: ");
        String p = sc.nextLine();

        isLogin = (u.equals(username) && p.equals(password)) ? true : false;

        if (isLogin) {
            System.out.println("Login berhasil!\n");
        } else {
            System.out.println("Login gagal, coba lagi. \n");
        }
    }

    public static void tampilkanBudaya() {
        System.out.println("=== Menu Sosial Budaya Kalimantan ===");
        System.out.println("1. Rumah Adat");
        System.out.println("2. Tarian Tradisional");
        System.out.println("3. Makanan Khas");
        System.out.println("4. Keluar");
    }

    public static String infoBudaya(int pilihan) {
        switch (pilihan) {
            case 1:
                return "Rumah Adat: Rumah Betang merupakan simbol kebersamaan, persatuan, dan kerukunan.";
            case 2:
                return "Tarian Tradisional: Tari Baksa Kembang Dan Tari Giring-Giring.";
            case 3:
                return "Makanan Khas: Soto Banjar, Dan Ikan Patin Bakar.";
            case 4:
                return "Terima kasih telah menggunakan sistem.";
            default:
                return "Pilihan tidak valid.";

        }
    }

    public static void main(String[] args) {
        int menuUtama;
        do {
            System.out.println("=== Sistem Informasi Sosial Budaya Kalimantan ===");
            System.out.println("1. Registrasi");
            System.out.println("2. Login");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            menuUtama = sc.nextInt();
            sc.nextLine();
            if (menuUtama == 1) {
                registrasi();
            } else if (menuUtama == 2) {
                login();
                if (isLogin) {
                    int pilihan;
                    do {
                        tampilkanBudaya();
                        System.out.print("Pilih menu budaya: ");
                        pilihan = sc.nextInt();
                        sc.nextLine();

                        System.out.println(infoBudaya(pilihan));
                        System.out.println();

                    } while (pilihan != 4);
                }
            } else if (menuUtama == 3) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.\n");
            }
        } while (menuUtama != 3);
    }
}

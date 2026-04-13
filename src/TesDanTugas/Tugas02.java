package TesDanTugas;

public class Tugas02 {

    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
        
        System.out.println("jumlah nilai = 4");
        
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
        
        System.out.println("jumlah nilai = 3");
    }
}

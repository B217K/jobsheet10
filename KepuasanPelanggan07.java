
import java.util.Scanner;

public class KepuasanPelanggan07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] nilai = new int[10][6];

        System.out.println("===== INPUT HASIL SURVEI =====");

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("\nResponden ke-"+ (i+1));
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai pertanyaan ke-"+ (j+1) +": ");
                nilai[i][j] = sc.nextInt();
            }
        }
        System.out.println("\n===== RATA-RATA SETIAP RESPONDEN =====");
        for (int i = 0; i < nilai.length; i++) {
            int total = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                total += nilai[i][j];
            }
            double rataRata = (double) total / nilai[i].length;
            System.out.println("Responden ke-"+ (i+1) +" = "+ rataRata);
        }
        System.out.println("\n===== RATA-RATA SETIAP PERTANYAAN =====");

        for (int j = 0; j < nilai[0].length; j++) {
            int total = 0;
            for (int i = 0; i < nilai.length; i++) {
                total += nilai[i][j];
            }
            double rataRata = (double) total / nilai.length;

            System.out.println("Pertanyaan ke-"+ (j+1) +" = "+ rataRata);
        }
        sc.close();
    }
}


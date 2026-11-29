
import java.util.Scanner;

public class SIAKAD07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jmlMahasiswa = sc.nextInt();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jmlMatKul = sc.nextInt();

        int[][] nilai = new int[jmlMahasiswa][jmlMatKul];

        for (int i = 0; i < nilai.length; i++){
            System.out.println("Input nilai mahasiswa ke-"+ (i+1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++){
                System.out.print("Nilai mata kuliah "+ (j+1) +": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai rata-rata: "+ totalPerSiswa/jmlMatKul);
        }
        System.out.println("\n==========================");
        System.out.print("Rata-rata Nilai setiap mata kuliah: ");

        for (int j = 0; j < 3; j++){
            double totalPerMaatkul = 0;

            for (int i = 0; i < 4; i++){
                totalPerMaatkul += nilai[i][j];
            }
            System.out.print(" Mata Kuliah "+ (j+1) +": "+ totalPerMaatkul/4);
        }
    }
}

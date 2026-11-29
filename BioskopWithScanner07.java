
import java.util.Scanner;

public class BioskopWithScanner07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int menu, baris, kolom;
        String nama, next;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("\n===== MENU BIOSKOP =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan nama penonton: ");
                    nama = sc.nextLine();

                    while (true) {
                        System.out.print("Masukkan nomor baris (1-4): ");
                        baris = sc.nextInt();

                        System.out.print("Masukkan nomor kolom (1-2): ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Nomor baris atau kolom tidak tersedia!");
                        }else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi!");
                        }else {
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("Data penonton berhasil disimpan!");
                            break;
                        }
                    }
                    break;
                    
                case 2:
                    System.out.println("\n===== DAFTAR PENONTON =====");

                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] + "\t");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    sc.close();
                    return;

                default:
                    System.out.println("Pilihan menu tidak tersedia!");
            }
        }
    }
}

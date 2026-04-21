/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistem_penilaian_produk;
import java.util.Scanner;

/**
 *
 * @author THEO SAMANGUN
 * 20/04/2025
 */
public class Sistem_Penilaian_Produk {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input produk
        System.out.println("SELAMAT DATANG ");
        System.out.println("Silahakn masukkan nama produk: ");
        String nama = input.nextLine();

        System.out.println("Masukkan kategori: ");
        String kategori = input.nextLine();

        produk produk = new produk(nama, kategori);

        int pilihan;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Rating");
            System.out.println("2. Lihat Info Produk");
            System.out.println("3. Keluar");
            System.out.println("Pilih: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Masukkan rating (1-5): ");
                    double rating = input.nextDouble();
                    produk.tambahRating(rating);
                    break;

                case 2:
                    produk.tampilkanInfo();
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 3);

        input.close();
    }
   
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistem_penilaian_produk;

/**
 *
 * @author INSTIKI
 */
public class produk {
    private String namaProduk;
    private String kategori;
    private double totalRating;
    private int jumlahReview;

    // Constructor
    public produk(String namaProduk, String kategori) {
        this.namaProduk = namaProduk;
        this.kategori = kategori;
        this.totalRating = 0;
        this.jumlahReview = 0;
    }

    // Method tambah rating
    public void tambahRating(double rating) {
        if (rating >= 1 && rating <= 5) {
            totalRating += rating;
            jumlahReview++;
            System.out.println("Rating berhasil ditambahkan.");
        } else {
            System.out.println("Rating harus antara 1 - 5.");
        }
    }

    // Hitung rata-rata
    public double hitungRataRating() {
        if (jumlahReview == 0) return 0;
        return totalRating / jumlahReview;
    }

    // Tampilkan info
    public void tampilkanInfo() {
        System.out.println("\n=== INFO PRODUK ===");
        System.out.println("Nama Produk : " + namaProduk);
        System.out.println("Kategori    : " + kategori);
        System.out.println("Jumlah Review : " + jumlahReview);
        System.out.println("Rata-rata Rating : " + hitungRataRating());
    }
}

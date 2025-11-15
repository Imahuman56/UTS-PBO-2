package javaapplication26;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Aplikasi Resep Masakan Sederhana
 * 
 * Aplikasi ini memungkinkan pengguna untuk melihat daftar resep, menambah resep,
 * dan mengekspor hingga mengimpor data resep (fitur dapat dikembangkan lebih lanjut).
 * 
 * @author 
 */
public class AplikasiResepMasakan {

    // Kelas untuk menyimpan data resep
    static class Resep {
        String nama;
        String bahan;
        String caraMemasak;

        public Resep(String nama, String bahan, String caraMemasak) {
            this.nama = nama;
            this.bahan = bahan;
            this.caraMemasak = caraMemasak;
        }

        @Override
        public String toString() {
            return "Resep: " + nama + "\nBahan: " + bahan + "\nCara Memasak: " + caraMemasak;
        }
    }

    // List untuk menyimpan resep
    private static ArrayList<Resep> daftarResep = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keluar = false;

        // Contoh resep awal
        daftarResep.add(new Resep("Nasi Goreng", "Nasi, Telur, Kecap, Bawang", "Tumis bawang, masukkan nasi dan telur, tambahkan kecap"));
        daftarResep.add(new Resep("Mie Goreng", "Mie, Sayur, Saos, Telur", "Rebus mie, tumis sayur, campur saos dan mie"));

        System.out.println("=== Aplikasi Resep Masakan ===");

        while (!keluar) {
            System.out.println("\nMenu:");
            System.out.println("1. Lihat Daftar Resep");
            System.out.println("2. Tambah Resep Baru");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu (1-3): ");

            int pilihan = Integer.parseInt(scanner.nextLine());

            switch (pilihan) {
                case 1:
                    tampilkanResep();
                    break;
                case 2:
                    tambahResep(scanner);
                    break;
                case 3:
                    keluar = true;
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        }

        scanner.close();
    }

    /**
     * Menampilkan semua resep yang ada
     */
    private static void tampilkanResep() {
        System.out.println("\nDaftar Resep:");
        if (daftarResep.isEmpty()) {
            System.out.println("Belum ada resep.");
        } else {
            for (int i = 0; i < daftarResep.size(); i++) {
                System.out.println((i + 1) + ".\n" + daftarResep.get(i).toString());
            }
        }
    }

    /**
     * Menambahkan resep baru ke daftar
     * @param scanner Scanner untuk input
     */
    private static void tambahResep(Scanner scanner) {
        System.out.print("Nama Resep: ");
        String nama = scanner.nextLine();
        System.out.print("Bahan-bahan: ");
        String bahan = scanner.nextLine();
        System.out.print("Cara Memasak: ");
        String cara = scanner.nextLine();

        daftarResep.add(new Resep(nama, bahan, cara));

        System.out.println("Resep berhasil ditambahkan!");
    }

}

package Ukl;
 import java.util.Scanner;

public class Ukl6 {
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama peminjam: ");
        String nama = input.nextLine();

        System.out.print("Judul buku: ");
        String judul = input.nextLine();

        System.out.print("Kategori buku (A/B/C): ");
        String kategori = input.nextLine().toUpperCase();

        System.out.print("Lama peminjaman (hari): ");
        int hari = input.nextInt();

        int tarif = 0;
        if (kategori.equals("A")) {
            tarif = 2000;
        } else if (kategori.equals("B")) {
            tarif = 1500;
        } else if (kategori.equals("C")) {
            tarif = 1000;
        } else {
            System.out.println("Kategori tidak valid.");
            return;
        }

        int biayaAwal = tarif * hari;

        int denda = 0;
        if (hari > 7) {
            denda = (hari - 7) * 500;
        }

        int total = biayaAwal + denda;
       
        System.out.println("\n--- RINCIAN PEMINJAMAN ---");
        System.out.println("Nama peminjam     : " + nama);
        System.out.println("Judul buku        : " + judul);
        System.out.println("Kategori buku     : " + kategori);
        System.out.println("Lama peminjaman   : " + hari + " hari");
        System.out.println("Biaya peminjaman  : Rp " + biayaAwal);
        System.out.println("Denda keterlambatan: Rp " + denda);
        System.out.println("Total biaya akhir : Rp " + total);

        input.close();
    }
}


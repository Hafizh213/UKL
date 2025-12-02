package Ukl;
 import java.util.ArrayList;
import java.util.Scanner;

public class Ukl7 {
   

 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Menyimpan data cookies
        ArrayList<String> namaCookies = new ArrayList<>();
        ArrayList<Integer> biayaProduksi = new ArrayList<>();
        ArrayList<Integer> pendapatan = new ArrayList<>();
        ArrayList<Integer> labaRugi = new ArrayList<>();
        ArrayList<String> status = new ArrayList<>();

        int totalLabaRugi = 0;
        int labaTertinggi = Integer.MIN_VALUE;
        String cookiesTerbaik = "";

        System.out.print("Masukkan jumlah jenis cookies: ");
        int jumlahJenis = input.nextInt();
        input.nextLine(); // buang newline

        for (int i = 0; i < jumlahJenis; i++) {
            System.out.println("\nCookies ke-" + (i + 1) + ":");

            System.out.print("Nama cookies: ");
            String nama = input.nextLine();

            System.out.print("Harga produksi per bungkus: ");
            int hargaProduksi = input.nextInt();

            System.out.print("Harga jual per bungkus: ");
            int hargaJual = input.nextInt();

            System.out.print("Jumlah terjual: ");
            int jumlahTerjual = input.nextInt();
            input.nextLine(); // buang newline

            int totalBiaya = hargaProduksi * jumlahTerjual;
            int totalPendapatan = hargaJual * jumlahTerjual;
            int selisih = totalPendapatan - totalBiaya;

            String hasil;
            if (selisih > 0) {
                hasil = "Laba";
            } else if (selisih < 0) {
                hasil = "Rugi";
            } else {
                hasil = "Impas";
            }

            // Simpan data
            namaCookies.add(nama);
            biayaProduksi.add(totalBiaya);
            pendapatan.add(totalPendapatan);
            labaRugi.add(selisih);
            status.add(hasil);

            totalLabaRugi += selisih;

            if (selisih > labaTertinggi) {
                labaTertinggi = selisih;
                cookiesTerbaik = nama;
            }
        }

        // Tampilkan hasil
        System.out.println("\n-------------------------------------------------------------------------");
        System.out.println("Nama Cookies   |  Total Biaya  |  Total Pendapatan  |  Laba/Rugi  | Status");
        System.out.println("-------------------------------------------------------------------------");

        for (int i = 0; i < jumlahJenis; i++) {
            System.out.printf("%-14s | Rp%,11d | Rp%,14d | Rp%,8d | %s\n",
                namaCookies.get(i),
                biayaProduksi.get(i),
                pendapatan.get(i),
                labaRugi.get(i),
                status.get(i));
        }

        System.out.println("-----------------------------------------------------------");
        System.out.printf("Total Laba/Rugi Keseluruhan: Rp%,d\n", totalLabaRugi);
        System.out.printf("Cookies dengan Laba Tertinggi: %s (Rp%,d)\n", cookiesTerbaik, labaTertinggi);

        input.close();
    }
}


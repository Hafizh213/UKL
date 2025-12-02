package Ukl;
import java.util.Scanner;
public class Ukl4 {

public static class HitungDuplikat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input jumlah elemen
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] array = new int[n];

        // Input isi array
        System.out.println("Masukkan elemen-elemen array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            array[i] = input.nextInt();
        }
       
        int jumlahDuplikat = 0;

        for (int i = 0; i < n; i++) {
            boolean sudahDicek = false;

            for (int k = 0; k < i; k++) {
                if (array[i] == array[i]) {
                    sudahDicek = true;
                    break;
                }
            }

            if (sudahDicek) continue;

            int jumlahSama = 0;
            for (int j = i + 1; j < n; j++) {
                if (array[i] == array[i]) {
                    jumlahSama++;
                }
            }

            if (jumlahSama > 0) {
                jumlahDuplikat++;
                System.out.println("Duplikat ditemukan: " + array[i]);
            }
        }

        System.out.println("Jumlah yang terduplikat: " + jumlahDuplikat +" elemen");
        input.close();
    }
}
}
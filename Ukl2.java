package Ukl;

import java.util.Scanner;

public class Ukl2 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah uang (dalam Rupiah): ");
        int jumlah = input.nextInt();
       
        int[] pecahan = {100000, 50000, 20000, 10000, 5000, 2000, 1000};

        for (int nilai : pecahan) {
            int lembar = jumlah / nilai;       
            if (lembar > 0) {
                System.out.println(lembar + " Lembar " + nilai);
                jumlah = jumlah % nilai;      
            }
        }

        input.close();
    }
}


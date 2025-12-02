package Ukl;
 import java.util.Scanner;
public class Ukl3 {
   


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            
            System.out.print("Masukkan bilangan pertama: ");
            int a = input.nextInt();

            System.out.print("Masukkan operator (* / %): ");
            String op = input.next();

            System.out.print("Masukkan bilangan kedua: ");
            int b = input.nextInt();

            System.out.print("Jawaban Anda: ");
            int jawaban = input.nextInt();

            
            int hasil;
            if (op.equals("*")) {
                hasil = a * b;
            } else if (op.equals("/")) {
                hasil = a / b;
            } else if (op.equals("%")) {
                hasil = a % b;
            } else {
                System.out.println("Operator tidak valid.");
                continue;
            }

           
            if (jawaban == hasil) {
                System.out.println(" Benar ");
            } else {
                System.out.println(" Salah. Jawaban yang benar: " + hasil);
            }

          
            System.out.print("Lanjut kuis? (y/n): ");
            String lanjut = input.next();
            if (lanjut.equalsIgnoreCase("n")) {
                break;
            }
        }

        input.close();
    }
}


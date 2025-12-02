package Ukl;
import java.util.Scanner;



public class Ukl1{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan sebuah bilangan: ");
        int angka = scanner.nextInt();
    
        if (Prima(angka)) {
            System.out.println(angka + " adalah bilangan prima");
        } else {
            System.out.println(angka + " bukan bilangan prima");
        }

        scanner.close();
    }

    public static boolean Prima(int n) {
        if (n <= 1) {
            return false; 
        }
    
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false; 
            }
        }
        return true;
    }
}

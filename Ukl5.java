package Ukl;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Ukl5 {
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        ArrayList<Integer> daduKomputer = new ArrayList<>();
        ArrayList<Integer> daduPemain = new ArrayList<>();

        int menangKomputer = 0;
        int menangPemain = 0;

        while (menangKomputer < 5 && menangPemain < 5) {
            System.out.print("Tekan ENTER untuk lempar dadu...");
            input.nextLine(); 

            int lemparKomputer = rand.nextInt(6) ; 
            int lemparPemain = rand.nextInt(6) ;

            daduKomputer.add(lemparKomputer);
            daduPemain.add(lemparPemain);

            System.out.println("Komputer melempar: " + lemparKomputer);
            System.out.println("Pemain melempar: " + lemparPemain);

            if (lemparKomputer > lemparPemain) {
                System.out.println("Komputer menang di ronde ini\n");
                menangKomputer++;
            } else if (lemparPemain > lemparKomputer) {
                System.out.println("Pemain menang di ronde ini\n");
                menangPemain++;
            } else {
                System.out.println("Seri!\n");
            }
        }

        System.out.println("\nRiwayat lemparan komputer: " + daduKomputer);
        System.out.println("Riwayat lemparan pemain: " + daduPemain);
        System.out.println("Total kemenangan komputer: " + menangKomputer);
        System.out.println("Total kemenangan pemain: " + menangPemain);



        System.out.println("Permainan selesai.");
        if (menangKomputer > menangPemain) {
            System.out.println("Pemenangnya adalah: Komputer");
        } else {
            System.out.println("Pemenangnya adalah: Pemain");
        }
        input.close();
    }
}




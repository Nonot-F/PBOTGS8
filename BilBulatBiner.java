
package tugas8;
import java.util.Scanner;


public class BilBulatBiner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan desimal: ");
        int angka = input.nextInt();

        String biner = Integer.toBinaryString(angka);

        System.out.println("Bilangan binernya adalah: " + biner);
    }
}

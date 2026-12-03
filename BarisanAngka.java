
package tugas8;

public class BarisanAngka {
    static void tampilkanAngka(int[] angka) {
        System.out.println("Barisan angka:");

        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);

            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }
    }

    public static void main(String[] args) {

        int[] angka = {6, 12, 24, 48, 96};

        tampilkanAngka(angka);
    }
}

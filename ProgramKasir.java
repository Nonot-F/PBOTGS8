
package tugas8;
import java.util.Scanner;

class Kasir {
    double harga;
    int jumlah;
    double diskon;

    Kasir(double harga) {
        this(harga, 1, 0);
    }

    Kasir(double harga, int jumlah) {
        this(harga, jumlah, 0);
    }

    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }
}

public class ProgramKasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        Kasir transaksi = new Kasir(harga, jumlah, diskon);

        System.out.println("Total harga: Rp" + transaksi.hitungTotal());
    }
}

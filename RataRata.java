
package tugas8;


class Hasil {
    double rataRata;

    Hasil(double rataRata) {
        this.rataRata = rataRata;
    }

    void tampilkan() {
        System.out.println("Nilai rata-rata: " + rataRata);
    }
}

class PengolahNilai {
    double[] nilai;

    PengolahNilai(double[] nilai) {
        this.nilai = nilai;
    }

    Hasil hitungRataRata() {
        double total = 0;

        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }

        double rataRata = total / nilai.length;

        return new Hasil(rataRata);
    }
}

public class RataRata {
    public static void main(String[] args) {

        double[] nilai = {80, 90, 75, 85, 70};

        PengolahNilai data = new PengolahNilai(nilai);

        Hasil hasil = data.hitungRataRata();

        hasil.tampilkan();
    }
}


package tugas8;


class PersegiPanjang {
    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return panjang * lebar;
    }
}

public class LuasHitam {

    static double hitungLuasHitam(
        PersegiPanjang luar,
        PersegiPanjang dalam
    ) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }

    public static void main(String[] args) {

        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang dalam = new PersegiPanjang(8, 4);

        double hasil = hitungLuasHitam(luar, dalam);

        System.out.println("Luas bidang hitam: " + hasil);
    }
}

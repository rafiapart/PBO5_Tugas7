
class PersegiPanjang {

    double panjang;
    double lebar;

    double hitungKeliling() {
        return 2 * (panjang + lebar);
    }
}

public class no2 {

    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang();
        pp.panjang = 10;
        pp.lebar = 5;

        double keliling = pp.hitungKeliling();
        System.out.println("Keliling Persegi Panjang: " + keliling);
    }
}

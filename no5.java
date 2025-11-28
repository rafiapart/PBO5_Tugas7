
class Rekursif {

    int faktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }
}

public class no5 {

    public static void main(String[] args) {
        Rekursif rekursif = new Rekursif();
        int angka = 5;
        int hasilFaktorial = rekursif.faktorial(angka);
        System.out.println("Faktorial dari " + angka + " adalah: " + hasilFaktorial);
    }
}


class TeksSumpah {

    String baris1;
    String baris2;
    String baris3;

    TeksSumpah(String b1, String b2, String b3) {
        this.baris1 = b1;
        this.baris2 = b2;
        this.baris3 = b3;
    }

    void tampilkan() {
        System.out.println(baris1);
        System.out.println(baris2);
        System.out.println(baris3);
    }
}

public class no4 {

    public static void main(String[] args) {
        TeksSumpah sumpah = new TeksSumpah(
                "Kami putra dan putri Indonesia,",
                "mengaku bertumpah darah yang satu,",
                "tanah air Indonesia."
        );
        sumpah.tampilkan();
    }
}

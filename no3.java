
class Tanggal {

    int tanggal;
    int bulan;
    int tahun;

    String TebakTahun(int bulanLahir, int tanggalLahir) {
        int hasil = (bulanLahir * 100) + tanggalLahir + tahun;
        return "Hasil: " + hasil + " (digit terakhir menunjukkan bulan dan tanggal lahir)";
    }
}

public class no3 {

    public static void main(String[] args) {
        Tanggal tgl = new Tanggal();
        tgl.tanggal = 13;
        tgl.bulan = 3;
        tgl.tahun = 2039;

        String hasilTebak = tgl.TebakTahun(tgl.bulan, tgl.tanggal);
        System.out.println(hasilTebak);
    }
}

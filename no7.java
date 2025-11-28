
class DataMahasiswa {

    String nama;
    String npm;
    String kelas;

    DataMahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkanData() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NPM: " + this.npm);
        System.out.println("Kelas: " + this.kelas);
    }
}

public class no7 {

    public static void main(String[] args) {
        DataMahasiswa mahasiswa1 = new DataMahasiswa("Budi", "552012492", "IF-1A");
        DataMahasiswa mahasiswa2 = new DataMahasiswa("Windah", "552030421", "IF-1B");

        System.out.println("Data Mahasiswa 1:");
        mahasiswa1.tampilkanData();

        System.out.println("\nData Mahasiswa 2:");
        mahasiswa2.tampilkanData();
    }
}

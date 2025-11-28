
class Mahasiswa {

    String nama;
    String npm;

    void tampil() {
        System.out.println("Nama: " + nama + ", NPM: " + npm);
    }
}

public class no1 {

    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.nama = "Alice";
        mhs1.npm = "123456789";
        mhs1.tampil();

        Mahasiswa mhs2 = new Mahasiswa();
        mhs2.nama = "Bob";
        mhs2.npm = "987654321";
        mhs2.tampil();
    }
}

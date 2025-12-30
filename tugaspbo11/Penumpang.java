package tugaspbo11;
abstract class Penumpang {
    protected String nama;
    protected String noTiket;

    public Penumpang(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    // Method abstract (abstraksi)
    public abstract double hitungHargaTiket();

    // Method tampilkanData (versi 1)
    public void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("No Tiket    : " + noTiket);
        System.out.println("Harga Tiket : Rp " + hitungHargaTiket());
    }

    // Method overloading (versi 2)
    public void tampilkanData(String jenis) {
        tampilkanData();
        System.out.println("Jenis       : " + jenis);
    }
}


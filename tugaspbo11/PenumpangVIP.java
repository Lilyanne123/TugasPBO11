package tugaspbo11;
class PenumpangVIP extends Penumpang {

    public PenumpangVIP(String nama, String noTiket) {
        super(nama, noTiket);
    }
    public double hitungHargaTiket() {
        return 100000;
    }
}

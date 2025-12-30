package tugaspbo11;
  class PenumpangReguler extends Penumpang {

    public PenumpangReguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // Overriding
    @Override
    public double hitungHargaTiket() {
        return 50000;
    }
}
  

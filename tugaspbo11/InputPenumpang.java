
package tugaspbo11;
import java.util.Scanner;

class InputPenumpang {
    protected Scanner input = new Scanner(System.in);

    public Penumpang inputData() {
        System.out.print("Masukkan Nama        : ");
        String nama = input.nextLine();

        System.out.print("Masukkan No Tiket    : ");
        String noTiket = input.nextLine();

        System.out.print("Jenis Penumpang (1=Reguler, 2=VIP): ");
        int jenis = input.nextInt();

        if (jenis == 1) {
            return new PenumpangReguler(nama, noTiket);
        } else {
            return new PenumpangVIP(nama, noTiket);
        }
    }
}

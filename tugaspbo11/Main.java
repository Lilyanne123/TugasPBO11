package tugaspbo11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Nama:");
        String nama = input.nextLine();

        System.out.println("Masukkan No Tiket:");
        String noTiket = input.nextLine();

        System.out.println("Jenis Penumpang (1 = Reguler, 2 = VIP):");
        int jenis = input.nextInt();

        Penumpang penumpang;

        if (jenis == 1) {
            penumpang = new PenumpangReguler(nama, noTiket);
        } else {
            penumpang = new PenumpangVIP(nama, noTiket);
        }

        System.out.println();
        System.out.println("Data Penumpang:");
        System.out.println("Nama        : " + penumpang.nama);
        System.out.println("No Tiket    : " + penumpang.noTiket);
        System.out.println("Harga Tiket : " + penumpang.hitungHargaTiket());

        input.close();
    }
}

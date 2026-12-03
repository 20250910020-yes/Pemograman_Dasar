package Modul_4;
import java.util.Scanner;
public class LATIHAN_MOD4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double tugas, uts, uas, NilaiAkhir;
        String mutu;

        System.out.print("Masukkan Nilai Tugas : ");
        tugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS : ");
        uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS : ");
        uas = input.nextDouble();

        NilaiAkhir = (6 * tugas + 2 * uts + 2 * uas) / 10;

        if (NilaiAkhir >= 0 && NilaiAkhir <= 50)
            mutu = "D";
        else if (NilaiAkhir <= 70)
            mutu = "C";
        else if (NilaiAkhir <= 90)
            mutu = "B";
        else if (NilaiAkhir <= 100)
            mutu = "A";
        else
            mutu = "Nilai tidak valid";

        System.out.println("\nNilai Akhir : " + NilaiAkhir);
        System.out.println("Mutu       : " + mutu);

        input.close();
    }
}

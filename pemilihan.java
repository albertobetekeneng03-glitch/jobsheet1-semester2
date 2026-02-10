import java.util.Scanner;
public class pemilihan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan nilai kuis: ");
        double kuis = input.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double uas = input.nextDouble();

        if (tugas < 0 || tugas > 100 || kuis < 0 || kuis > 100 ||
            uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            System.out.println("Nilai tidak valid");
            return;
        }

        double nilaiAkhir = (0.2 * tugas) + (0.2 * kuis) + (0.3 * uts) + (0.4 * uas);

        String huruf;
        if (nilaiAkhir >= 85) huruf = "A";
        else if (nilaiAkhir >= 80) huruf = "B+";
        else if (nilaiAkhir >= 70) huruf = "B";
        else if (nilaiAkhir >= 65) huruf = "C+";
        else if (nilaiAkhir >= 60) huruf = "C";
        else if (nilaiAkhir >= 50) huruf = "D";
        else huruf = "E";

        String keterangan = (huruf.equals("A") 
        || huruf.equals("B+") 
        || huruf.equals("B")
        || huruf.equals("C+") 
        || huruf.equals("C")) ? "LULUS" : "TIDAK LULUS";

        System.out.println("Nilai akhir = " + nilaiAkhir);
        System.out.println("Nilai huruf = " + huruf);
        System.out.println("Keterangan  = " + keterangan);
    }
}
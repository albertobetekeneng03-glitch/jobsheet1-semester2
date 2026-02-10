import java.util.Scanner;

public class array {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ===== DATA TETAP =====
        String[] namaMK = {
            "Pemrograman Dasar",
            "Matematika Dasar",
            "Sistem Digital",
            "Pengantar TI",
            "Bahasa Inggris",
            "Pancasila"
        };

        int[] sks = {3, 3, 3, 2, 2, 2};
        // ======================

        double totalNilai = 0;
        int totalSKS = 0;

        System.out.println("=== INPUT NILAI ANGKA ===");

        for (int i = 0; i < namaMK.length; i++) {

            System.out.print(namaMK[i] + " : ");
            double nilai = input.nextDouble();

            double bobot;

            if (nilai >= 85) bobot = 4;
            else if (nilai >= 80) bobot = 3.5;
            else if (nilai >= 70) bobot = 3;
            else if (nilai >= 65) bobot = 2.5;
            else if (nilai >= 60) bobot = 2;
            else if (nilai >= 50) bobot = 1;
            else bobot = 0;

            totalNilai += bobot * sks[i];
            totalSKS += sks[i];
        }

        double ip = totalNilai / totalSKS;

        System.out.println("\nTotal SKS = " + totalSKS);
        System.out.println("IP Semester = " + ip);
    }
}

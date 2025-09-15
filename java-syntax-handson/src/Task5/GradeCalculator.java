package Task5;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM PERHITUNGAN NILAI ===");

        // Input data mahasiswa
        System.out.print("Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Mata Kuliah: ");
        String mataKuliah = scanner.nextLine();

        // Input komponen nilai dengan validasi
        double nilaiTugas = inputNilai(scanner, "Nilai Tugas (0-100): ");
        double nilaiUTS   = inputNilai(scanner, "Nilai UTS (0-100): ");
        double nilaiUAS   = inputNilai(scanner, "Nilai UAS (0-100): ");

        // Hitung nilai akhir (bobot: Tugas 30%, UTS 30%, UAS 40%)
        double nilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);

        // Tentukan grade huruf
        char gradeHuruf;
        String keterangan;

        if (nilaiAkhir >= 85) {
            gradeHuruf = 'A';
            keterangan = "Sangat Baik";
        } else if (nilaiAkhir >= 70) {
            gradeHuruf = 'B';
            keterangan = "Baik";
        } else if (nilaiAkhir >= 60) {
            gradeHuruf = 'C';
            keterangan = "Cukup";
        } else if (nilaiAkhir >= 50) {
            gradeHuruf = 'D';
            keterangan = "Kurang";
        } else {
            gradeHuruf = 'E';
            keterangan = "Gagal";
        }

        // Konversi ke skala 4.0 (misalnya: A=4, B=3, C=2, D=1, E=0)
        double nilaiSkala4;
        switch (gradeHuruf) {
            case 'A': nilaiSkala4 = 4.0; break;
            case 'B': nilaiSkala4 = 3.0; break;
            case 'C': nilaiSkala4 = 2.0; break;
            case 'D': nilaiSkala4 = 1.0; break;
            default:  nilaiSkala4 = 0.0;
        }

        // Status kelulusan
        String status = (nilaiAkhir >= 60) ? "Lulus" : "Tidak Lulus";

        // Output hasil
        System.out.println("\n=== HASIL PERHITUNGAN NILAI ===");
        System.out.println("Mahasiswa     : " + nama);
        System.out.println("Mata Kuliah   : " + mataKuliah);
        System.out.println("Nilai Tugas   : " + nilaiTugas);
        System.out.println("Nilai UTS     : " + nilaiUTS);
        System.out.println("Nilai UAS     : " + nilaiUAS);
        System.out.println("Nilai Akhir   : " + String.format("%.2f", nilaiAkhir));
        System.out.println("Grade         : " + gradeHuruf);
        System.out.println("Keterangan    : " + keterangan);
        System.out.println("Skala 4.0     : " + nilaiSkala4);
        System.out.println("Status        : " + status);

        scanner.close();
    }

    // Method untuk validasi input nilai 0-100
    private static double inputNilai(Scanner scanner, String pesan) {
        double nilai;
        while (true) {
            System.out.print(pesan);
            nilai = scanner.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                break;
            } else {
                System.out.println("⚠️ Nilai harus dalam rentang 0 - 100. Coba lagi!");
            }
        }
        return nilai;
    }
}

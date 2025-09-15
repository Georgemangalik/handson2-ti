package Task3;
public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        System.out.println("\n1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss! Pecahan hilang

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        System.out.println("\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow! di luar batas int

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        System.out.println("\n3. Konversi Mata Uang:");
        double rupiah = 15_750.75; // nilai rupiah terhadap dollar
        int dolar = (int) rupiah;  // Data loss! pecahan hilang

        System.out.println("Rupiah asli: " + rupiah);
        System.out.println("Setelah casting ke int (Dollar): " + dolar);

        System.out.println("\n4. Pengukuran Jarak GPS:");
        double jarakAsli = 12.3456789; // km
        float jarakGPS = (float) jarakAsli; // Presisi hilang

        System.out.println("Jarak asli (double): " + jarakAsli);
        System.out.println("Setelah casting ke float: " + jarakGPS);

        System.out.println("\n5. Perhitungan Waktu (Milidetik):");
        long waktuMs = 3_600_000L; // 1 jam dalam milidetik
        int waktuInt = (int) waktuMs; // masih muat, tapi jika nilai lebih besar bisa overflow

        System.out.println("Waktu asli (long, ms): " + waktuMs);
        System.out.println("Setelah casting ke int: " + waktuInt);
    }
}

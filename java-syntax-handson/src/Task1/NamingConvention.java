package Task1;
public class NamingConvention {
    public static void main(String[] args) {
        // Buat variabel dengan nama yang mengikuti camelCase
        String namaLengkapMahasiswa = "George Mangalik";
        String nomorIndukMahasiswa = "2381039";
        double ipkSemesterLalu = 3.43;
        boolean statusAktifKuliah = true;
        String alamatRumah = "Unai, Bandung";
        int jumlahSksYangDiambil = 20;

        // Tampilkan semua data
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("Nama Lengkap       : " + namaLengkapMahasiswa);
        System.out.println("NIM                : " + nomorIndukMahasiswa);
        System.out.println("IPK Semester Lalu  : " + ipkSemesterLalu);
        System.out.println("Status Aktif Kuliah: " + (statusAktifKuliah ? "Aktif" : "Tidak Aktif"));
        System.out.println("Alamat Rumah       : " + alamatRumah);
        System.out.println("Jumlah SKS Diambil : " + jumlahSksYangDiambil);
    }
}

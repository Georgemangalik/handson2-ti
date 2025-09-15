package Task2;
import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        int angka1 = scanner.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = scanner.nextInt();

        // Hitung hasil operasi
        int penjumlahan = angka1 + angka2;
        int pengurangan = angka1 - angka2;
        int perkalian = angka1 * angka2;
        int pembagian = (angka2 != 0) ? (angka1 / angka2) : 0; // jika angka2 = 0, hasil 0
        int modulus = (angka2 != 0) ? (angka1 % angka2) : 0;   // modulus juga dicek

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println(angka1 + " + " + angka2 + " = " + penjumlahan);
        System.out.println(angka1 + " - " + angka2 + " = " + pengurangan);
        System.out.println(angka1 + " * " + angka2 + " = " + perkalian);

        if (angka2 != 0) {
            System.out.println(angka1 + " / " + angka2 + " = " + pembagian);
            System.out.println(angka1 + " % " + angka2 + " = " + modulus);
        } else {
            System.out.println(angka1 + " / " + angka2 + " = Error (pembagian dengan nol)");
            System.out.println(angka1 + " % " + angka2 + " = Error (modulus dengan nol)");
        }

        scanner.close();
    }
}

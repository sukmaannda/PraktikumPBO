package Jobsheet1;
import java.util.Scanner;
public class Kalkulator {

    public static double tambah(double a, double b) {
        return a + b;
    }

    public static double kurang(double a, double b) {
        return a - b;
    }

    public static double kali(double a, double b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Pembagian dengan nol tidak diperbolehkan.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Kalkulator Sederhana ===");
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        System.out.println("Pilih operasi (+, -, *, /): ");
        char operasi = scanner.next().charAt(0);

        double hasil = 0;
        boolean valid = true;

        try {
            switch (operasi) {
                case '+':
                    hasil = tambah(angka1, angka2);
                    break;
                case '-':
                    hasil = kurang(angka1, angka2);
                    break;
                case '*':
                    hasil = kali(angka1, angka2);
                    break;
                case '/':
                    hasil = bagi(angka1, angka2);
                    break;
                default:
                    System.out.println("Operasi tidak valid.");
                    valid = false;
            }
            if (valid) {
                System.out.println("Hasil: " + hasil);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
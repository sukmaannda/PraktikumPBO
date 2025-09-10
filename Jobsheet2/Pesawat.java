package Jobsheet2;
import java.util.Scanner;
public class Pesawat {
    public String maskapai;
    public String jenis;
    public int kapasitas;

    public void displayInfo() {
        System.out.println("Maskapai : " + maskapai);
        System.out.println("Jenis    : " + jenis);
        System.out.println("Kapasitas: " + kapasitas + " penumpang");
    }

    public void terbang() {
        System.out.println("Pesawat " + maskapai + " sedang lepas landas.");
    }

    public void mendarat() {
        System.out.println("Pesawat " + maskapai + " sedang mendarat.");
    }
}
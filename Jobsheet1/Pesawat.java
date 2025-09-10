package Jobsheet1;
  import java.util.Scanner;
public class Pesawat {

    public static void terbang(String namaPesawat) {
        System.out.println("Pesawat " + namaPesawat + " sedang lepas landas dan terbang di udara.");
    }

    public static void mendarat(String namaPesawat) {
        System.out.println("Pesawat " + namaPesawat + " sedang mendarat dengan selamat.");
    }

    public static void main(String[] args) {
        String[] maskapai = {
            "Garuda Indonesia", "Lion Air", "AirAsia", "Emirates", "Qatar Airways",
            "Singapore Airlines", "Batik Air", "Etihad", "ANA", "Japan Airlines"
        };

        String[] jenis = {
            "Penumpang", "Militer", "Kargo", "Penumpang", "Penumpang",
            "Penumpang", "Militer", "Kargo", "Penumpang", "Penumpang"
        };

        int[] kapasitas = {180, 220, 150, 300, 350, 250, 200, 280, 190, 210};

        for (int i = 0; i < maskapai.length; i++) {
            System.out.println("\n--- Pesawat " + (i + 1) + " ---");
            System.out.println("Maskapai : " + maskapai[i]);
            System.out.println("Jenis    : " + jenis[i]);
            System.out.println("Kapasitas: " + kapasitas[i] + " penumpang");


            terbang(maskapai[i]);
            mendarat(maskapai[i]);
        }
    }
}
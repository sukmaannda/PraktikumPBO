package Jobsheet2;
import java.util.Scanner;
public class PesawatDemo {
    public static void main(String[] args) {

        Pesawat p1 = new Pesawat();
        p1.maskapai = "Garuda Indonesia";
        p1.jenis = "Penumpang";
        p1.kapasitas = 180;

        Pesawat p2 = new Pesawat();
        p2.maskapai = "Lion Air";
        p2.jenis = "Penumpang";
        p2.kapasitas = 220;

        p1.displayInfo();
        p1.terbang();
        p1.mendarat();

        System.out.println();

        p2.displayInfo();
        p2.terbang();
        p2.mendarat();

        p2.kapasitas = 250;
        System.out.println("\nUpdate kapasitas Lion Air:");
        p2.displayInfo();
    }
}

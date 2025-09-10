package Jobsheet2;
import java.util.Scanner;
public class BarangDemo {
    public static void main(String[] args) {
        Barang b1 = new Barang();

        b1.kode = "BRG001";
        b1.nama = "Laptop ASUS";
        b1.hargaKotor = 10000000;
        b1.diskon = 0.1; 

        b1.displayInfo();
    }
}
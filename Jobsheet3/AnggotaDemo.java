package Jobsheet3;
import java.util.Scanner;
public class AnggotaDemo {
    public static void main(String[] args) {
        Anggota anggota1 = new Anggota("111333444", "Sukma Ananda Putri", 5000000);

        System.out.println("Nama Anggota: " + anggota1.getNama());
        System.out.println("Limit Pinjaman: " + anggota1.getLimitPeminjaman());

        System.out.println("\nMeminjam uang 4.000.000...");
        anggota1.pinjam(4000000);
        System.out.println("Jumlah pinjaman saat ini: " + anggota1.getJumlahPinjaman());

        System.out.println("\nMembayar angsuran 200.000...");
        anggota1.angsur(200000); 
        System.out.println("Jumlah pinjaman saat ini: " + anggota1.getJumlahPinjaman());

        System.out.println("\nMembayar angsuran 500.000...");
        anggota1.angsur(500000); 
        System.out.println("Jumlah pinjaman saat ini: " + anggota1.getJumlahPinjaman());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas_besar_irun;
import java.util.Scanner;

/**
 *
 * @author acer
 */
public class Tugas_besar_irun {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner inputKonsol = new Scanner(System.in);
        
        int totalPembayaran = 0;
        int jumlahTotalPorsi = 0;
        String daftarPesananTerperinci = "";
        
        while (true) {
            System.out.println("\n=== Menu Spesial Restoran Kami! ===");
            System.out.println("1. Sajian Ayam - Rp. 15.000");
            System.out.println("2. Sajian Ikan - Rp. 20.000");
            System.out.println("3. Sajian Daging - Rp. 30.000 (Harga Promo: Rp.25.000!)");
            System.out.println("4. Sajian Sayur - Rp. 10.000");
            System.out.println("0. Selesai dan Lanjutkan ke Pembayaran");

            System.out.print("Silakan masukkan pilihan Anda (0-4): ");
            int pilihanMenu = inputKonsol.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            String namaHidangan = "";
            int hargaHidangan = 0;

            switch (pilihanMenu) {
                case 1:
                    namaHidangan = "Sajian Ayam";
                    hargaHidangan = 15000;
                    break;
                case 2:
                    namaHidangan = "Sajian Ikan";
                    hargaHidangan = 20000;
                    break;
                case 3:
                    namaHidangan = "Sajian Daging";
                    hargaHidangan = 25000;
                    break;
                case 4:
                    namaHidangan = "Sajian Sayur";
                    hargaHidangan = 10000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan masukkan nomor yang benar.");
                    continue;
            }

            System.out.print("Masukkan jumlah porsi yang Anda inginkan untuk " + namaHidangan + ": ");
            int porsi = inputKonsol.nextInt();

            int subtotal = hargaHidangan * porsi;

            totalPembayaran += subtotal;
            jumlahTotalPorsi += porsi;

            daftarPesananTerperinci += namaHidangan + " x" + porsi + " = Rp. " + subtotal + "\n";

            System.out.println("Pesanan berhasil ditambahkan: " + namaHidangan + " sebanyak " + porsi + " porsi (Subtotal: Rp. " + subtotal + ")");
        }

        System.out.println("\n=== Rincian Pesanan Anda ===");
        System.out.println(daftarPesananTerperinci);
        System.out.println("Total Porsi Keseluruhan: " + jumlahTotalPorsi);
        System.out.println("Jumlah Total Pembayaran: Rp. " + totalPembayaran);

        inputKonsol.close();
    }
}

    
    


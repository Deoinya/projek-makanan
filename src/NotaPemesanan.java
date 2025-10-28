import java.util.Scanner;

public class NotaPemesanan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Makanan[] menu = {
                new Makanan("Nasi Goreng", 15000),
                new Makanan("Mie Ayam",    12000),
                new Makanan("Ayam Geprek", 18000),
                new Makanan("Es Teh",      5000),
                new Makanan("Kopi Hitam",  8000)
        };

        System.out.println("=== Daftar Menu Restoran ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.print((i + 1) + ". ");
            menu[i].tampilkanInfo();
        }

        System.out.print("\nMasukkan nomor menu yang ingin dipesan: ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan jumlah pesanan: ");

        int jumlah = input.nextInt();

        double total = menu[pilihan - 1].harga * jumlah;

        System.out.println("\n=== NOTA PEMESANAN ===");
        System.out.println("Nama Makanan : " + menu[pilihan - 1].nama);
        System.out.println("Harga Satuan : Rp " + menu[pilihan - 1].harga);
        System.out.println("Jumlah       : " + jumlah);
        System.out.println("---------------------------");
        System.out.println("Total Bayar  : Rp " + total);
        System.out.println("===========================");
        System.out.println("Terima kasih telah memesan!");

        input.close();
    }
}

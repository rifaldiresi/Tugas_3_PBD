package src;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_MENU = "menu.txt";
    private static final String FILE_STRUK = "struk.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();

        try {
            menu.muatDariFile(FILE_MENU);
        } catch (IOException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n===== MENU UTAMA RESTORAN =====");
            System.out.println("1. Tambah item menu");
            System.out.println("2. Tampilkan menu restoran");
            System.out.println("3. Buat pesanan pelanggan");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            switch (sc.nextLine()) {
                case "1":
                    tambahItemMenu(sc, menu);
                    try {
                        menu.simpanKeFile(FILE_MENU);
                    } catch (IOException e) {
                        System.out.println("Gagal menyimpan menu.");
                    }
                    break;

                case "2":
                    menu.tampilkanMenu();
                    break;

                case "3":
                    prosesPesanan(sc, menu);
                    break;

                case "4":
                    jalan = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        sc.close();
    }

    private static void tambahItemMenu(Scanner sc, Menu menu) {
        System.out.println("\n=== Tambah Item Menu ===");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih jenis: ");

        String jenis = sc.nextLine();

        try {
            switch (jenis) {
                case "1":
                    System.out.print("Nama makanan: ");
                    String nm = sc.nextLine();
                    System.out.print("Harga: ");
                    double hm = Double.parseDouble(sc.nextLine());
                    System.out.print("Jenis makanan: ");
                    String jm = sc.nextLine();
                    menu.tambahItem(new Makanan(nm, hm, jm));
                    break;

                case "2":
                    System.out.print("Nama minuman: ");
                    String nmin = sc.nextLine();
                    System.out.print("Harga: ");
                    double hmin = Double.parseDouble(sc.nextLine());
                    System.out.print("Jenis minuman: ");
                    String jmin = sc.nextLine();
                    menu.tambahItem(new Minuman(nmin, hmin, jmin));
                    break;

                case "3":
                    System.out.print("Nama diskon: ");
                    String nd = sc.nextLine();
                    System.out.print("Persen diskon: ");
                    double pd = Double.parseDouble(sc.nextLine());
                    menu.tambahItem(new Diskon(nd, pd));
                    break;

                default:
                    System.out.println("Jenis tidak valid.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Input angka tidak valid.");
        }
    }

    private static void prosesPesanan(Scanner sc, Menu menu) {
        if (menu.getItems().isEmpty()) {
            System.out.println("Menu kosong.");
            return;
        }

        Pesanan pesanan = new Pesanan();
        boolean lanjut = true;

        while (lanjut) {
            menu.tampilkanMenu();
            System.out.print("Pilih nomor item (0 untuk selesai): ");

            try {
                int idx = Integer.parseInt(sc.nextLine());
                if (idx == 0) {
                    lanjut = false;
                } else {
                    MenuItem item = menu.getItemByIndex(idx - 1);
                    if (item instanceof Diskon) {
                        System.out.println("Diskon tidak bisa dipesan.");
                    } else {
                        pesanan.tambahPesanan(item);
                        System.out.println("Ditambahkan: " + item.getNama());
                    }
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid.");
            }
        }

        Diskon diskon = menu.cariDiskonTerbesar();
        pesanan.tampilkanStruk(diskon);

        try {
            pesanan.simpanStrukKeFile(FILE_STRUK, diskon);
            System.out.println("Struk disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk.");
        }
    }
}


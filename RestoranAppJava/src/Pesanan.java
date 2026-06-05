package src;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private List<MenuItem> itemsDipesan = new ArrayList<>();

    public void tambahPesanan(MenuItem item) {
        itemsDipesan.add(item);
    }

    public double hitungTotalSebelumDiskon() {
        double total = 0;
        for (MenuItem item : itemsDipesan) {
            if (!(item instanceof Diskon)) {
                total += item.getHarga();
            }
        }
        return total;
    }

    public double hitungTotalSetelahDiskon(Diskon diskon) {
        double total = hitungTotalSebelumDiskon();
        if (diskon != null) {
            total -= total * diskon.getPersenDiskon() / 100.0;
        }
        return total;
    }

    public void tampilkanStruk(Diskon diskon) {
    System.out.println("===== STRUK PESANAN =====");

    for (MenuItem item : itemsDipesan) {
        if (!(item instanceof Diskon)) {
            System.out.println("- " + item.getNama() + " : Rp " + item.getHarga());
        }
    }

    double totalSebelum = hitungTotalSebelumDiskon();
    System.out.println("Total sebelum diskon : Rp " + totalSebelum);

    if (diskon != null) {
        System.out.println("Diskon diterapkan    : " + diskon.getPersenDiskon() + "%");
    }

    double totalSetelah = hitungTotalSetelahDiskon(diskon);
    System.out.println("Total setelah diskon : Rp " + totalSetelah);

    System.out.println("=========================");
}

    public void simpanStrukKeFile(String namaFile, Diskon diskon) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile))) {
            bw.write("===== STRUK PESANAN =====\n");
            for (MenuItem item : itemsDipesan) {
                if (!(item instanceof Diskon)) {
                    bw.write("- " + item.getNama() + " : Rp " + item.getHarga() + "\n");
                }
            }

            double totalSebelum = hitungTotalSebelumDiskon();
            bw.write("Total sebelum diskon : Rp " + totalSebelum + "\n");

            if (diskon != null) {
                bw.write("Diskon diterapkan    : " + diskon.getPersenDiskon() + "%\n");
            }

            bw.write("Total setelah diskon : Rp " + hitungTotalSetelahDiskon(diskon) + "\n");
            bw.write("=========================\n");
        }
    }
}

package src;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<MenuItem> items = new ArrayList<>();

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public void tampilkanMenu() {
        if (items.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }
        int i = 1;
        for (MenuItem item : items) {
            System.out.print(i + ". ");
            item.tampilMenu();
            i++;
        }
    }

    public MenuItem getItemByIndex(int index) {
        return items.get(index);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void simpanKeFile(String namaFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile))) {
            for (MenuItem item : items) {
                bw.write(item.toFileString());
                bw.newLine();
            }
        }
    }

    public void muatDariFile(String namaFile) throws IOException {
        items.clear();
        File file = new File(namaFile);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(namaFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 3) continue;

                String tipe = parts[0];
                String nama = parts[1];

                switch (tipe) {
                    case "MAKANAN":
                        items.add(new Makanan(nama, Double.parseDouble(parts[2]), parts[3]));
                        break;
                    case "MINUMAN":
                        items.add(new Minuman(nama, Double.parseDouble(parts[2]), parts[3]));
                        break;
                    case "DISKON":
                        items.add(new Diskon(nama, Double.parseDouble(parts[2])));
                        break;
                }
            }
        }
    }

    public Diskon cariDiskonTerbesar() {
        Diskon max = null;
        for (MenuItem item : items) {
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                if (max == null || d.getPersenDiskon() > max.getPersenDiskon()) {
                    max = d;
                }
            }
        }
        return max;
    }
}

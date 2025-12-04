import java.util.ArrayList;
import java.util.Scanner;

class Buku {
    String judul;
    String penulis;
    int tahun;
    boolean dipinjam = false; // status apakah buku sedang dipinjam

    public Buku(String judul, String penulis, int tahun) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
    }
}

public class SistemPerpustakaan{

    static Scanner in = new Scanner(System.in);
    static ArrayList<Buku> daftarBuku = new ArrayList<>(); // ArrayList dinamis

    public static void main(String[] args) {
        tambahDummy();      // tambah data awal
        tampilkanBuku();    // tampilkan daftar awal

        int pilihan;
        do {
            System.out.println("=== SISTEM PERPUSTAKAAN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Sort Judul (A-Z)");
            System.out.println("4. Cari Buku (Judul)");
            System.out.println("5. Pinjam Buku");
            System.out.println("6. Kembalikan Buku");
            System.out.println("7. Total Buku Yang Ada");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = in.nextInt();

            System.out.println();

            switch (pilihan) {
                case 1 -> tambahBuku();
                case 2 -> tampilkanBuku();
                case 3 -> { sortJudul(); tampilkanBuku(); }
                case 4 -> cariBuku();
                case 5 -> pinjamBuku();
                case 6 -> kembalikanBuku();
                case 7 -> laporanRekursif();
                case 0 -> System.out.println("Terima kasih!");
                default -> System.out.println("Pilihan tidak valid.\n");
            }

        } while (pilihan != 0);
    }

    // ========== Data Dummy  ==========
    static void tambahDummy() {
        daftarBuku.add(new Buku("Laskar Pelangi", "Andrea Hirata", 2005));
        daftarBuku.add(new Buku("Bumi", "Tere Liye", 2014));
        daftarBuku.add(new Buku("Negeri 5 Menara", "Ahmad Fuadi", 2009));
        daftarBuku.add(new Buku("Hujan", "Tere Liye", 2016));
        daftarBuku.add(new Buku("Ayat-Ayat Cinta", "Habiburrahman", 2004));
    }

    // ========== Tambah Buku dari Input ==========
    static void tambahBuku() {
        in.nextLine();
        System.out.print("Judul: ");
        String judul = in.nextLine();
        System.out.print("Penulis: ");
        String penulis = in.nextLine();
        System.out.print("Tahun: ");
        int tahun = in.nextInt();

        daftarBuku.add(new Buku(judul, penulis, tahun));
        System.out.println(">> Buku ditambahkan!\n");
    }

    // ========== Tampilkan Semua Buku ==========
    static void tampilkanBuku() {
        System.out.println("==== DAFTAR BUKU ====");
        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku buku = daftarBuku.get(i);
            String status = buku.dipinjam ? " (Dipinjam)" : "";
            System.out.println((i + 1) + ". " + buku.judul +
                    " | " + buku.penulis + " | " + buku.tahun + status);
        }
        System.out.println();
    }

    // ====================== QUICK SORT JUDUL ======================
    static void sortJudul() {
        quickSortJudul(0, daftarBuku.size() - 1);
    }

    static void quickSortJudul(int low, int high) {
        if (low < high) {
            int p = partitionJudul(low, high);
            quickSortJudul(low, p - 1);
            quickSortJudul(p + 1, high);
        }
    }

    static int partitionJudul(int low, int high) {
        Buku pivot = daftarBuku.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (daftarBuku.get(j).judul.compareToIgnoreCase(pivot.judul) <= 0) {
                i++;
                // swap
                Buku tmp = daftarBuku.get(i);
                daftarBuku.set(i, daftarBuku.get(j));
                daftarBuku.set(j, tmp);
            }
        }

        // swap pivot ke posisi yang benar
        Buku tmp = daftarBuku.get(i + 1);
        daftarBuku.set(i + 1, daftarBuku.get(high));
        daftarBuku.set(high, tmp);

        return i + 1;
    }

    // ========== Cari Buku (Binary Search Rekursif) ==========
    static void cariBuku() {
        in.nextLine();
        System.out.print("Judul yang dicari: ");
        String key = in.nextLine();

        sortJudul();

        int idx = binarySearch(key);

        if (idx != -1) {
            Buku buku = daftarBuku.get(idx);
            System.out.println(">> Ditemukan: " + buku.judul + " | " + buku.penulis + " | " + buku.tahun);
        } else {
            System.out.println(">> Tidak ditemukan.");
        }
        System.out.println();
    }

    static int binarySearch(String key) {
        return binarySearchRekursif(key, 0, daftarBuku.size() - 1);
    }

    static int binarySearchRekursif(String key, int left, int right) {
        if (left > right) return -1;

        int mid = (left + right) / 2;
        int cmp = key.compareToIgnoreCase(daftarBuku.get(mid).judul);

        if (cmp == 0) return mid;
        else if (cmp > 0) 
            return binarySearchRekursif(key, mid + 1, right);
        else 
            return binarySearchRekursif(key, left, mid - 1);
    }

    // ========== Pinjam Buku ==========
    static void pinjamBuku() {
        in.nextLine();
        System.out.print("Judul buku yang dipinjam: ");
        String j = in.nextLine();

        int idx = binarySearch(j);

        if (idx == -1) {
            System.out.println(">> Buku tidak ditemukan.\n");
            return;
        }

        Buku buku = daftarBuku.get(idx);
        if (buku.dipinjam) System.out.println(">> Buku sudah dipinjam!\n");
        else {
            buku.dipinjam = true;
            System.out.println(">> Buku berhasil dipinjam!\n");
        }
    }

    // ========== Kembalikan Buku ==========
    static void kembalikanBuku() {
        in.nextLine();
        System.out.print("Judul buku yang dikembalikan: ");
        String j = in.nextLine();

        int idx = binarySearch(j);

        if (idx == -1) {
            System.out.println(">> Buku tidak ditemukan.\n");
            return;
        }

        Buku buku = daftarBuku.get(idx);
        if (!buku.dipinjam) System.out.println(">> Buku tidak sedang dipinjam.\n");
        else {
            buku.dipinjam = false;
            System.out.println(">> Buku berhasil dikembalikan!\n");
        }
    }

    // ========== Hitung Total Buku (Rekursif) ==========
    static int totalRekursif(int i) {
        if (i == daftarBuku.size()) return 0;
        return 1 + totalRekursif(i + 1);
    }

    static void laporanRekursif() {
        System.out.println("Total buku (rekursif): " + totalRekursif(0) + "\n");
    }
}
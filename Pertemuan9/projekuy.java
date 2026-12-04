package Pertemuan9;

import java.util.Scanner;

public class projekuy {
    static Scanner input = new Scanner(System.in);

    static void tampilMenu() {
        System.out.println("\n=== SISTEM LAUNDRY ===");
        System.out.println("1. Tambah Pesanan");
        System.out.println("2. Lihat Semua Pesanan");
        System.out.println("3. Ubah Status Pesanan");
        System.out.println("4. Total Pendapatan");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    static void tambahPesanan() {
        if (PengelolaLaundry.getJumlah() >= 50) {
            System.out.println("Data sudah penuh!");
            return;
        }
        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();
        System.out.println("1. Cuci Kering  (Rp5.000/kg)");
        System.out.println("2. Cuci Setrika (Rp7.000/kg)");
        System.out.println("3. Setrika Saja (Rp4.000/kg)");
        System.out.print("Pilih layanan: ");
        int jenis = input.nextInt();
        if (jenis < 1 || jenis > 3) {
            input.nextLine();
            System.out.println("Layanan tidak valid!");
            return;
        }
        System.out.print("Berat (kg): ");
        double berat = input.nextDouble();
        input.nextLine();
        if (berat <= 0) {
            System.out.println("Berat harus lebih dari 0!");
            return;
        }
        PesananLaundry p = new PesananLaundry(nama, Layanan.getNamaLayanan(jenis), berat,
                                Layanan.hitungHarga(jenis, berat), "Proses", "Reguler");
        if (PengelolaLaundry.tambah(p)) {
            System.out.println("Pesanan berhasil ditambahkan!");
            p.tampilkanInformasi();
        } else {
            System.out.println("Data sudah penuh!");
        }
    }

    static void prosesUbahStatus() {
        if (PengelolaLaundry.getJumlah() == 0) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        System.out.print("Nomor pesanan: ");
        int no = input.nextInt();
        if (no < 1 || no > PengelolaLaundry.getJumlah()) {
            input.nextLine();
            System.out.println("Nomor pesanan tidak ditemukan.");
            return;
        }
        System.out.println("1. Proses");
        System.out.println("2. Selesai");
        System.out.println("3. Diambil");
        System.out.print("Status baru: ");
        int status = input.nextInt();
        input.nextLine();
        PengelolaLaundry.ubahStatus(no, status);
    }

    public static void main(String[] args) {
        int menu;
        do {
            tampilMenu();
            menu = input.nextInt();
            input.nextLine();
            switch (menu) {
                case 1: tambahPesanan(); break;
                case 2: PengelolaLaundry.lihatSemua(); break;
                case 3: prosesUbahStatus(); break;
                case 4:
                    System.out.println("Total pendapatan (pesanan diambil): Rp"
                        + (long) PengelolaLaundry.hitungPendapatan());
                    break;
                case 0: System.out.println("Terima kasih!"); break;
                default: System.out.println("Menu tidak tersedia.");
            }
        } while (menu != 0);
        input.close();
    }
}

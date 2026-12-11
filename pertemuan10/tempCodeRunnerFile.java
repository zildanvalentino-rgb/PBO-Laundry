package pertemuan10;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Hewan> daftarHewan = new ArrayList<>();

        int pilihan;

        System.out.println("================================");
        System.out.println("      PROGRAM DATA HEWAN");
        System.out.println("================================");

        do {
            System.out.println("\nPILIH JENIS AKTIVITAS HEWAN:");
            System.out.println("1. Hewan Melompat");
            System.out.println("2. Hewan Menggali");
            System.out.println("3. Hewan Memanjat");
            System.out.println("0. Selesai Input");
            System.out.print("Masukkan pilihan: ");

            pilihan = Integer.parseInt(input.nextLine());

            if (pilihan == 0) {
                break;
            }

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan tidak tersedia!");
                continue;
            }

            // Input data umum hewan
            System.out.println("\n--- INPUT DATA HEWAN ---");

            System.out.print("Masukkan nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan habitat: ");
            String habitat = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = Integer.parseInt(input.nextLine());

            // Memilih jenis hewan
            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan jarak lompatan (meter): ");
                    double jarak = Double.parseDouble(input.nextLine());

                    daftarHewan.add(
                        new HewanMelompat(nama, habitat, umur, jarak)
                    );
                    break;

                case 2:
                    System.out.print("Masukkan kedalaman galian (meter): ");
                    double kedalaman = Double.parseDouble(input.nextLine());

                    daftarHewan.add(
                        new HewanMenggali(nama, habitat, umur, kedalaman)
                    );
                    break;

                case 3:
                    System.out.print("Masukkan tinggi panjatan (meter): ");
                    double tinggi = Double.parseDouble(input.nextLine());

                    daftarHewan.add(
                        new HewanMemanjat(nama, habitat, umur, tinggi)
                    );
                    break;
            }

            System.out.println("\nData hewan berhasil ditambahkan!");

        } while (true);

        // Menampilkan seluruh data hewan
        System.out.println("\n================================");
        System.out.println("       HASIL DATA HEWAN");
        System.out.println("================================");

        for (Hewan h : daftarHewan) {

            h.info();

            h.bergerak();

            System.out.println("--------------------------------");
        }

        System.out.println("Program selesai.");

        input.close();
    }
}
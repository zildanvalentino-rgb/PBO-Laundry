package Pertemuan9;

public class Layanan {
    public static String getNamaLayanan(int jenis) {
        if (jenis == 1) return "Cuci Kering";
        else if (jenis == 2) return "Cuci Setrika";
        else if (jenis == 3) return "Setrika Saja";
        return "Tidak valid";
    }

    public static double getHargaPerKg(int jenis) {
        switch (jenis) {
            case 1: return 5000;
            case 2: return 7000;
            case 3: return 4000;
            default: return 0;
        }
    }

    // Diskon 10% jika berat minimal 10 kg
    public static double hitungHarga(int jenis, double berat) {
        double hasil = getHargaPerKg(jenis) * berat;
        if (berat >= 10) {
            hasil = hasil - (hasil * 0.1);
        }
        return hasil;
    }
}

package Pertemuan9;

public class PengelolaLaundry {
    private static PesananLaundry[] daftarPesanan = new PesananLaundry[50];
    private static int jumlah = 0;

    public static int getJumlah() {
        return jumlah;
    }

    public static boolean tambah(PesananLaundry p) {
        if (jumlah >= 50) {
            return false;
        }
        daftarPesanan[jumlah] = p;
        jumlah++;
        return true;
    }

    public static void lihatSemua() {
        if (jumlah == 0) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            daftarPesanan[i].tampilkanInformasi();
        }
    }

    public static void ubahStatus(int no, int status) {
        String statusBaru;
        switch (status) {
            case 1: statusBaru = "Proses"; break;
            case 2: statusBaru = "Selesai"; break;
            case 3: statusBaru = "Diambil"; break;
            default:
                System.out.println("Status tidak valid!");
                return;
        }
        daftarPesanan[no - 1].setStatus(statusBaru);
        System.out.println("Status berhasil diubah!");
    }

    public static double hitungPendapatan() {
        double total = 0;
        for (int i = 0; i < jumlah; i++) {
            if (daftarPesanan[i].getStatus().equalsIgnoreCase("Diambil")) {
                total += daftarPesanan[i].getTotal();
            }
        }
        return total;
    }
}

package Pertemuan9;

// Pesanan menjadi kelas induk untuk PesananLaundry.
public class Pesanan {
    private String nama;
    private String layanan;
    private double berat;
    private double total;
    private String status;

    public Pesanan(String nama, String layanan, double berat, double total, String status) {
        this.nama = nama;
        this.layanan = layanan;
        this.berat = berat;
        this.total = total;
        this.status = status;
    }

    public String getNama() { return nama; }
    public String getLayanan() { return layanan; }
    public double getBerat() { return berat; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }

    public void setNama(String nama) { this.nama = nama; }
    public void setLayanan(String layanan) { this.layanan = layanan; }

    public void setBerat(double berat) {
        if (berat > 0) {
            this.berat = berat;
        }
    }

    public void setTotal(double total) {
        if (total >= 0) {
            this.total = total;
        }
    }

    public void setStatus(String status) {
        if (status.equals("Proses") || status.equals("Selesai") || status.equals("Diambil")) {
            this.status = status;
        }
    }
}

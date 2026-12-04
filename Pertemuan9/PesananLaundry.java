package Pertemuan9;

public class PesananLaundry extends Pesanan {
    private String jenisPaket;

    public PesananLaundry(String nama, String layanan, double berat,
                          double total, String status, String jenisPaket) {
        super(nama, layanan, berat, total, status);
        this.jenisPaket = jenisPaket;
    }

    public String getJenisPaket() { return jenisPaket; }
    public void setJenisPaket(String jenisPaket) { this.jenisPaket = jenisPaket; }

    public void tampilkanInformasi() {
        System.out.println("\n=== INFORMASI PESANAN ===");
        System.out.println("Nama        : " + getNama());
        System.out.println("Layanan     : " + getLayanan());
        System.out.println("Berat       : " + getBerat() + " kg");
        System.out.println("Total       : Rp" + (long) getTotal());
        System.out.println("Status      : " + getStatus());
        System.out.println("Jenis Paket : " + jenisPaket);
    }
}

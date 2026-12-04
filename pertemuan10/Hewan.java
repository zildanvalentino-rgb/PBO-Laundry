package pertemuan10;

public abstract class Hewan {

    private String nama;
    private String habitat;
    private int umur;

    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }

    public String getNama()    { return nama; }
    public String getHabitat() { return habitat; }
    public int getUmur()       { return umur; }

    protected void catatLogGerak(String jenisGerak) {
        System.out.println("[LOG] " + nama + " sedang: " + jenisGerak);
    }

    public void info() {
        System.out.println("Nama    : " + nama);
        System.out.println("Habitat : " + habitat);
        System.out.println("Umur    : " + umur + " tahun");
    }

    // Method abstrak: wajib di-override anak kelas (dasar polymorphism)
    public abstract void bergerak();
}
package pertemuan10;

public class HewanMenggali extends Hewan {

    private double kedalamanGalian;

    public HewanMenggali(String nama, String habitat, int umur, double kedalamanGalian) {
        super(nama, habitat, umur);
        this.kedalamanGalian = kedalamanGalian;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Menggali");
        System.out.println("-> " + getNama() + " (umur " + getUmur()
                + " thn) menggali tanah di " + getHabitat()
                + " sedalam " + kedalamanGalian + " meter.");
    }
}
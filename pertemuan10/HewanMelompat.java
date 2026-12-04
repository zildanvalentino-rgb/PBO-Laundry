package pertemuan10;

public class HewanMelompat extends Hewan {

    private double jarakLompatan;

    public HewanMelompat(String nama, String habitat, int umur, double jarakLompatan) {
        super(nama, habitat, umur);
        this.jarakLompatan = jarakLompatan;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Melompat");
        System.out.println("-> " + getNama() + " (umur " + getUmur()
                + " thn) melompat di " + getHabitat()
                + " sejauh " + jarakLompatan + " meter.");
    }
}
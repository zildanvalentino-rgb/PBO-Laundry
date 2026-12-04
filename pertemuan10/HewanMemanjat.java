package pertemuan10;

public class HewanMemanjat extends Hewan {

    private double tinggiPanjatan;

    public HewanMemanjat(String nama, String habitat, int umur,
                         double tinggiPanjatan) {
        super(nama, habitat, umur);
        this.tinggiPanjatan = tinggiPanjatan;
    }

    @Override
    public void bergerak() {
        super.catatLogGerak("Memanjat");

        System.out.println("Aktivitas " +  getNama()
                + ": Memanjat setinggi " + tinggiPanjatan + " meter.");
    }
}
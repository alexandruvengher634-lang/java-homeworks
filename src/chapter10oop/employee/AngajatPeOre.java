package chapter10oop.employee;

public class AngajatPeOre
        extends Angajat {

    // plata pentru o ora
    private double plataPeOra;

    // numarul de ore lucrate
    private int numarOreLucrate;

    // departament
    private String departament;

    // constructor
    public AngajatPeOre(
            String nume,
            double salariuDeBaza,
            double plataPeOra,
            int numarOreLucrate,
            String departament
    ) {

        super(nume, salariuDeBaza);

        this.plataPeOra = plataPeOra;
        this.numarOreLucrate = numarOreLucrate;
        this.departament = departament;
    }

    // calcul salariu total
    public double calculeazaSalariuTotal() {

        return salariuDeBaza +
                (plataPeOra * numarOreLucrate);
    }

    @Override
    public void afiseazaInformatii() {

        System.out.println(
                "===== Angajat Pe Ore ====="
        );

        super.afiseazaInformatii();

        System.out.println(
                "Plata pentru o ora: "
                        + plataPeOra
        );

        System.out.println(
                "Numar ore lucrate: "
                        + numarOreLucrate
        );

        System.out.println(
                "Departament: "
                        + departament
        );

        System.out.println(
                "Salariu total: "
                        + calculeazaSalariuTotal()
        );

        System.out.println();
    }
}

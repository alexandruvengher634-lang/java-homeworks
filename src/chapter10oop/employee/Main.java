package chapter10oop.employee;

public class Main {
    public static void main(String[] args) {
        AngajatPermanent angajat1 =
                new AngajatPermanent(
                        "Ion",
                        12000,
                        2000,
                        30
                );

        AngajatPermanent angajat2 =
                new AngajatPermanent(
                        "Maria",
                        15000,
                        2500,
                        25
                );


        AngajatPeOre angajat3 =
                new AngajatPeOre(
                        "Vasile",
                        3000,
                        120,
                        40,
                        "Depozit"
                );

        AngajatPeOre angajat4 =
                new AngajatPeOre(
                        "Elena",
                        2500,
                        100,
                        35,
                        "Marketing"
                );


        angajat1.afiseazaInformatii();
        angajat2.afiseazaInformatii();

        angajat3.afiseazaInformatii();
        angajat4.afiseazaInformatii();
    }
}
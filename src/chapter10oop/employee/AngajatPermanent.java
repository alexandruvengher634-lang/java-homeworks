package chapter10oop.employee;

public class AngajatPermanent extends Angajat {

    private double bonusAnual;
    private int zileConcediu;

    // constructor
    public AngajatPermanent( String nume, double salariuDeBaza, double bonusAnual, int zileConcediu) {
    super(nume, salariuDeBaza);}

    public double calculeazaSalariuTotal (){
        return salariuDeBaza + bonusAnual;
    }

    @Override
    public void afiseazaInformatii(){
        System.out.println(
                "===== Angajat Permanent ====="
        );

        super.afiseazaInformatii();

        System.out.println(
                "Bonus anual: "
                        + bonusAnual
        );

        System.out.println(
                "Zile concediu: "
                        + zileConcediu
        );

        System.out.println(
                "Salariu total: "
                        + calculeazaSalariuTotal()
        );

        System.out.println();
    }
}
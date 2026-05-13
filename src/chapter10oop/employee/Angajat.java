package chapter10oop.employee;

public class Angajat {
    protected String nume;
    protected double salariuDeBaza;
    public Angajat(String nume, double salariuDeBaza) {
        this.nume = nume;
        this.salariuDeBaza = salariuDeBaza;
    }
    public void afiseazaInformatii (){
        System.out.println("Nume angajat: " + nume);
        System.out.println("Salariu debaza: " + salariuDeBaza);
    }

}

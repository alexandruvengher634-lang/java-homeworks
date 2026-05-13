package accessmodifiers;

public class SavingsAccount {

    private double sold;
    private static double rataAnuala;

    public SavingsAccount(double sold) {
        this.sold = sold;
    }

    public final void calculeazaDobandaLunara() {
        double dobanda = sold * rataAnuala / 12;
        sold += dobanda;
    }

    public static void modificaRataDobanzii(double rataNoua) {
        rataAnuala = rataNoua;
    }

    public double getSold() {
        return sold;
    }
}